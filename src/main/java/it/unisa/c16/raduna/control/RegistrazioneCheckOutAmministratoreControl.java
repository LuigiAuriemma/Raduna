package it.unisa.c16.raduna.control;

import it.unisa.c16.raduna.service.EsitoVerificaCheckOutNeed;
import it.unisa.c16.raduna.service.RegistrazioneCheckOutAmministratoreService;
import it.unisa.c16.raduna.service.RegistrazioneCheckOutException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.transaction.TransactionException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class RegistrazioneCheckOutAmministratoreControl {

    private static final Logger LOGGER =
            LoggerFactory.getLogger(RegistrazioneCheckOutAmministratoreControl.class);
    private static final String NEED_LIST_PATH = "/pubblico-amministratore/needs";
    private static final String CHECKOUT_PATH =
            NEED_LIST_PATH + "/{idNeed}/candidature/{idCandidatura}/check-out-amministratore";

    private final RegistrazioneCheckOutAmministratoreService service;

    public RegistrazioneCheckOutAmministratoreControl(
            final RegistrazioneCheckOutAmministratoreService service) {
        this.service = service;
    }

    @PostMapping(CHECKOUT_PATH)
    public String registraCheckOut(
            @PathVariable("idNeed") final long idNeed,
            @PathVariable("idCandidatura") final long idCandidatura,
            final Authentication authentication,
            final RedirectAttributes redirectAttributes) {
        try {
            final EsitoVerificaCheckOutNeed esito = service.registraCheckOut(
                    idNeed, idCandidatura, authentication.getName());
            redirectAttributes.addFlashAttribute(
                    "messaggio",
                    esito.tuttiIPartecipantiHannoCheckout()
                            ? "Check-out registrato. Puoi riprovare la chiusura del Need."
                            : "Check-out registrato. Registra i check-out mancanti "
                                    + "per gli altri volontari.");
            if (!esito.tuttiIPartecipantiHannoCheckout()) {
                redirectAttributes.addFlashAttribute(
                        "volontariSenzaCheckout",
                        esito.volontariSenzaCheckout());
                redirectAttributes.addFlashAttribute(
                        "candidatureSenzaCheckout",
                        esito.candidatureSenzaCheckout());
                redirectAttributes.addFlashAttribute("idNeedCheckOut", idNeed);
            }
        } catch (RegistrazioneCheckOutException exception) {
            redirectAttributes.addFlashAttribute("errore", exception.getMessage());
        } catch (DataAccessException | TransactionException exception) {
            LOGGER.error(
                    "Errore durante la registrazione del check-out "
                            + "per la candidatura {} del Need {}.",
                    idCandidatura,
                    idNeed,
                    exception);
            redirectAttributes.addFlashAttribute(
                    "errore",
                    "Il check-out non è stato registrato. Riprova più tardi.");
        }
        return "redirect:" + NEED_LIST_PATH;
    }

    @ExceptionHandler(AccessDeniedException.class)
    public ResponseEntity<Void> accessoNegato() {
        return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
    }
}
