package it.unisa.c16.raduna.control;

import it.unisa.c16.raduna.model.NeedDaPubblicare;
import it.unisa.c16.raduna.service.PubblicazioneNeedException;
import it.unisa.c16.raduna.service.PubblicazioneNeedService;
import it.unisa.c16.raduna.service.PubblicazioneNeedService.NeedPubblicazioneFormData;
import jakarta.servlet.http.HttpSession;
import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class PubblicazioneNeedControl {

    private static final String BASE_PATH = "/pubblico-amministratore/needs/nuovo";
    private static final String FORM_VIEW = "pubblicazione-need";
    private static final String SUMMARY_VIEW = "riepilogo-pubblicazione-need";
    private static final String FORM_SESSION_KEY = "pubblicazioneNeedForm";
    private static final String SUMMARY_SESSION_KEY = "pubblicazioneNeedSummary";

    private final PubblicazioneNeedService service;

    public PubblicazioneNeedControl(final PubblicazioneNeedService service) {
        this.service = service;
    }

    @GetMapping(BASE_PATH)
    public String mostraModulo(
            final Authentication authentication,
            final HttpSession session,
            final Model model) {
        session.removeAttribute(FORM_SESSION_KEY);
        session.removeAttribute(SUMMARY_SESSION_KEY);
        model.addAttribute("form", new PubblicazioneNeedForm());
        popolaOpzioni(model, authentication.getName());
        return FORM_VIEW;
    }

    @PostMapping(BASE_PATH + "/anteprima")
    public String mostraRiepilogo(
            @ModelAttribute("form") final PubblicazioneNeedForm form,
            final Authentication authentication,
            final HttpSession session,
            final Model model) {
        try {
            NeedDaPubblicare riepilogo = service.prepara(
                    authentication.getName(), toFormData(form));
            session.setAttribute(FORM_SESSION_KEY, form);
            session.setAttribute(SUMMARY_SESSION_KEY, riepilogo);
            model.addAttribute("riepilogo", riepilogo);
            return SUMMARY_VIEW;
        } catch (PubblicazioneNeedException exception) {
            model.addAttribute("errore", exception.getMessage());
            model.addAttribute("campoErrore", exception.getCampo());
            popolaOpzioni(model, authentication.getName());
            return FORM_VIEW;
        }
    }

    @PostMapping(BASE_PATH + "/indietro")
    public String tornaAlModulo(
            final Authentication authentication,
            final HttpSession session,
            final Model model,
            final RedirectAttributes redirectAttributes) {
        Object form = session.getAttribute(FORM_SESSION_KEY);
        if (!(form instanceof PubblicazioneNeedForm)) {
            redirectAttributes.addFlashAttribute(
                    "errore", "La sessione di pubblicazione è scaduta. Ricompila il modulo.");
            return "redirect:" + BASE_PATH;
        }
        model.addAttribute("form", form);
        popolaOpzioni(model, authentication.getName());
        return FORM_VIEW;
    }

    @PostMapping(BASE_PATH + "/annulla")
    public String annulla(final HttpSession session) {
        session.removeAttribute(FORM_SESSION_KEY);
        session.removeAttribute(SUMMARY_SESSION_KEY);
        return "redirect:/pubblico-amministratore/needs";
    }

    @PostMapping(BASE_PATH + "/pubblica")
    public String pubblica(
            final Authentication authentication,
            final HttpSession session,
            final Model model,
            final RedirectAttributes redirectAttributes) {
        Object formObject = session.getAttribute(FORM_SESSION_KEY);
        Object summaryObject = session.getAttribute(SUMMARY_SESSION_KEY);
        if (!(formObject instanceof PubblicazioneNeedForm)
                || !(summaryObject instanceof NeedDaPubblicare riepilogo)) {
            redirectAttributes.addFlashAttribute(
                    "errore", "La sessione di pubblicazione è scaduta. Ricompila il modulo.");
            return "redirect:" + BASE_PATH;
        }

        try {
            service.pubblica(
                    authentication.getName(),
                    toFormData((PubblicazioneNeedForm) formObject));
            session.removeAttribute(FORM_SESSION_KEY);
            session.removeAttribute(SUMMARY_SESSION_KEY);
            redirectAttributes.addFlashAttribute(
                    "messaggio", "Need pubblicato correttamente.");
            return "redirect:/pubblico-amministratore/needs";
        } catch (PubblicazioneNeedException exception) {
            model.addAttribute("form", formObject);
            model.addAttribute("errore", exception.getMessage());
            model.addAttribute("campoErrore", exception.getCampo());
            popolaOpzioni(model, authentication.getName());
            return FORM_VIEW;
        } catch (DataAccessException exception) {
            model.addAttribute("riepilogo", riepilogo);
            model.addAttribute(
                    "errore",
                    "Il Need non è stato pubblicato a causa di un errore di salvataggio.");
            return SUMMARY_VIEW;
        }
    }

    @ExceptionHandler(AccessDeniedException.class)
    public ResponseEntity<Void> accessoNegato() {
        return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
    }

    private void popolaOpzioni(final Model model, final String emailAmministratore) {
        model.addAttribute("emergenze", service.emergenzeAttive(emailAmministratore));
        model.addAttribute("gravitaDisponibili", service.gravitaAmmesse());
        model.addAttribute("competenzeDisponibili", service.competenzeAmmesse());
        model.addAttribute("mezziDisponibili", service.mezziAmmessi());
    }

    private NeedPubblicazioneFormData toFormData(final PubblicazioneNeedForm form) {
        return new NeedPubblicazioneFormData(
                form.getIdEmergenza(),
                form.getNome(),
                form.getIndirizzoIntervento(),
                form.getDescrizione(),
                form.getGravita(),
                form.getCompetenzeRichieste(),
                form.getMezziRichiesti(),
                form.getNumeroVolontariRichiesti());
    }
}
