package it.unisa.c16.raduna.control;

import it.unisa.c16.raduna.model.EmergenzaAttiva;
import it.unisa.c16.raduna.service.PubblicazioneAvvisoException;
import it.unisa.c16.raduna.service.PubblicazioneAvvisoService;
import it.unisa.c16.raduna.service.PubblicazioneAvvisoService.AvvisoPubblicazioneFormData;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.transaction.TransactionException;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class AvvisiControl {

    private static final Logger LOGGER = LoggerFactory.getLogger(AvvisiControl.class);
    private static final String BASE_PATH = "/pubblico-amministratore/avvisi/nuovo";
    private static final String FORM_VIEW = "pubblicazione-avviso";
    private static final String LOAD_ERROR =
            "Non è stato possibile caricare le emergenze. Riprova più tardi.";
    private static final String SAVE_ERROR =
            "Non è stato possibile pubblicare l'avviso. I dati inseriti sono conservati; riprova.";

    private final PubblicazioneAvvisoService service;

    public AvvisiControl(final PubblicazioneAvvisoService service) {
        this.service = service;
    }

    @GetMapping(BASE_PATH)
    public String mostraModulo(
            final Authentication authentication,
            final Model model) {
        final PubblicazioneAvvisoForm form = new PubblicazioneAvvisoForm();
        model.addAttribute("form", form);
        model.addAttribute("postFallito", false);
        model.addAttribute("emergenze", List.of());
        model.addAttribute("elencoCaricato", false);
        try {
            caricaEmergenze(model, authentication.getName(), form);
        } catch (DataAccessException | TransactionException exception) {
            LOGGER.error(
                    "Errore database durante il caricamento delle emergenze ({}).",
                    exception.getClass().getSimpleName());
            model.addAttribute("errore", LOAD_ERROR);
        }
        return FORM_VIEW;
    }

    @PostMapping(BASE_PATH)
    public String pubblica(
            @ModelAttribute("form") final PubblicazioneAvvisoForm form,
            final Authentication authentication,
            final Model model,
            final RedirectAttributes redirectAttributes) {
        try {
            service.pubblica(
                    authentication.getName(),
                    new AvvisoPubblicazioneFormData(
                            form.getIdEmergenza(), form.getTitolo(), form.getTesto()));
            redirectAttributes.addFlashAttribute(
                    "messaggio", "Avviso pubblicato correttamente.");
            return "redirect:" + BASE_PATH;
        } catch (PubblicazioneAvvisoException exception) {
            preparaModuloDopoErrore(
                    form,
                    authentication.getName(),
                    exception.getMessage(),
                    exception.getCampo(),
                    model);
        } catch (DataAccessException | TransactionException exception) {
            LOGGER.error(
                    "Errore database durante la pubblicazione dell'avviso ({}).",
                    exception.getClass().getSimpleName());
            preparaModuloDopoErrore(
                    form, authentication.getName(), SAVE_ERROR, null, model);
        }
        return FORM_VIEW;
    }

    @ExceptionHandler(AccessDeniedException.class)
    public ResponseEntity<Void> accessoNegato() {
        return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
    }

    private void preparaModuloDopoErrore(
            final PubblicazioneAvvisoForm form,
            final String emailAmministratore,
            final String errore,
            final String campoErrore,
            final Model model) {
        model.addAttribute("form", form);
        model.addAttribute("postFallito", true);
        model.addAttribute("errore", errore);
        model.addAttribute("campoErrore", campoErrore);
        model.addAttribute("emergenze", List.of());
        model.addAttribute("elencoCaricato", false);
        try {
            caricaEmergenze(model, emailAmministratore, form);
        } catch (DataAccessException | TransactionException exception) {
            LOGGER.error(
                    "Errore database durante il ricaricamento delle emergenze ({}).",
                    exception.getClass().getSimpleName());
            model.addAttribute("emergenzaNonDisponibile",
                    form.getIdEmergenza() != null && !form.getIdEmergenza().isBlank());
        }
    }

    private void caricaEmergenze(
            final Model model,
            final String emailAmministratore,
            final PubblicazioneAvvisoForm form) {
        final List<EmergenzaAttiva> emergenze = service.emergenzeAttive(emailAmministratore);
        model.addAttribute("emergenze", emergenze);
        model.addAttribute("elencoCaricato", true);
        model.addAttribute(
                "emergenzaNonDisponibile",
                form.getIdEmergenza() != null
                        && !form.getIdEmergenza().isBlank()
                        && emergenze.stream().noneMatch(
                                emergenza -> Long.toString(emergenza.idEmergenza())
                                        .equals(form.getIdEmergenza())));
    }
}
