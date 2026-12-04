package it.unisa.c16.raduna.control;

import it.unisa.c16.raduna.service.CheckInNeedException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.transaction.TransactionException;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class CheckInNeedControl {

    private static final Logger LOGGER =
            LoggerFactory.getLogger(CheckInNeedControl.class);
    private static final String PATH = "/volontario/partecipazioni";
    private static final String ERRORE_TECNICO =
            "Non è stato possibile registrare il check-in. Riprova più tardi.";

    private final DatiPartecipazioniControl datiPartecipazioniControl;

    public CheckInNeedControl(
            final DatiPartecipazioniControl datiPartecipazioniControl) {
        this.datiPartecipazioniControl = datiPartecipazioniControl;
    }

    @PostMapping(PATH + "/{idCandidatura}/check-in")
    public String registraCheckIn(
            @PathVariable("idCandidatura") final long idCandidatura,
            final Authentication authentication,
            final RedirectAttributes redirectAttributes) {
        final String dettaglioPath = "redirect:" + PATH
                + "/" + idCandidatura + "/dettaglio";
        try {
            datiPartecipazioniControl.registraCheckIn(
                    idCandidatura, authentication.getName());
            redirectAttributes.addFlashAttribute(
                    "messaggio", "Check-in registrato correttamente.");
        } catch (CheckInNeedException exception) {
            redirectAttributes.addFlashAttribute("errore", exception.getMessage());
        } catch (DataAccessException | TransactionException exception) {
            LOGGER.error(
                    "Errore durante la registrazione del check-in per la candidatura {}.",
                    idCandidatura,
                    exception);
            redirectAttributes.addFlashAttribute("errore", ERRORE_TECNICO);
        }
        return dettaglioPath;
    }
}
