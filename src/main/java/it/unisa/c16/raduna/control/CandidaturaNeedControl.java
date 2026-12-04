package it.unisa.c16.raduna.control;

import it.unisa.c16.raduna.model.DettaglioNeed;
import it.unisa.c16.raduna.service.CandidaturaNeedException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.transaction.TransactionException;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class CandidaturaNeedControl {

    private static final Logger LOGGER =
            LoggerFactory.getLogger(CandidaturaNeedControl.class);
    private static final String PATH = "/volontario/needs";
    private static final String VIEW_NAME = "dettagli-need";
    private static final String MESSAGGIO_SUCCESSO =
            "Candidatura inviata. È in attesa di valutazione da parte del pubblico "
                    + "amministratore.";
    private static final String ERRORE_VERIFICA =
            "Non è stato possibile avviare la candidatura. Riprova più tardi.";
    private static final String ERRORE_REGISTRAZIONE =
            "La candidatura non è stata inviata. Riprova più tardi.";

    private final DatiPartecipazioniControl datiPartecipazioniControl;

    public CandidaturaNeedControl(
            final DatiPartecipazioniControl datiPartecipazioniControl) {
        this.datiPartecipazioniControl = datiPartecipazioniControl;
    }

    @GetMapping(PATH + "/{idNeed}/candidatura")
    public String mostraConfermaCandidatura(
            @PathVariable("idNeed") final long idNeed,
            final Authentication authentication,
            final Model model,
            final RedirectAttributes redirectAttributes) {
        try {
            final DettaglioNeed need = datiPartecipazioniControl.verificaCandidatura(
                    idNeed,
                    authentication.getName());
            model.addAttribute("need", need);
            model.addAttribute("mostraConfermaCandidatura", true);
            return VIEW_NAME;
        } catch (CandidaturaNeedException exception) {
            if (exception.motivo()
                    == CandidaturaNeedException.Motivo.NEED_INESISTENTE) {
                throw new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        exception.getMessage());
            }
            redirectAttributes.addFlashAttribute("avviso", exception.getMessage());
        } catch (DataAccessException | TransactionException exception) {
            LOGGER.error(
                    "Errore durante l'avvio della candidatura per il Need {} ({}).",
                    idNeed,
                    exception.getClass().getSimpleName());
            redirectAttributes.addFlashAttribute("errore", ERRORE_VERIFICA);
        }
        return percorsoDettagli(idNeed);
    }

    @PostMapping(PATH + "/{idNeed}/candidatura")
    public String confermaCandidatura(
            @PathVariable("idNeed") final long idNeed,
            final Authentication authentication,
            final RedirectAttributes redirectAttributes) {
        try {
            datiPartecipazioniControl.registraCandidatura(
                    idNeed,
                    authentication.getName());
            redirectAttributes.addFlashAttribute("messaggio", MESSAGGIO_SUCCESSO);
        } catch (CandidaturaNeedException exception) {
            if (exception.motivo()
                    == CandidaturaNeedException.Motivo.NEED_INESISTENTE) {
                throw new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        exception.getMessage());
            }
            redirectAttributes.addFlashAttribute("avviso", exception.getMessage());
        } catch (DataAccessException | TransactionException exception) {
            LOGGER.error(
                    "Errore durante la registrazione della candidatura per il Need {} ({}).",
                    idNeed,
                    exception.getClass().getSimpleName());
            redirectAttributes.addFlashAttribute("errore", ERRORE_REGISTRAZIONE);
        }
        return percorsoDettagli(idNeed);
    }

    private String percorsoDettagli(final long idNeed) {
        return "redirect:" + PATH + "/" + idNeed;
    }
}
