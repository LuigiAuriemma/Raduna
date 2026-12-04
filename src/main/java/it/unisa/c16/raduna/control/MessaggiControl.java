package it.unisa.c16.raduna.control;

import it.unisa.c16.raduna.model.EsitoInvioSollecito;
import it.unisa.c16.raduna.service.SollecitoException;
import it.unisa.c16.raduna.service.SollecitoRisorseMancantiService;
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
public class MessaggiControl {

    private static final Logger LOGGER =
            LoggerFactory.getLogger(MessaggiControl.class);
    private static final String NEED_LIST_PATH = "/pubblico-amministratore/needs";
    private static final String NEED_REMINDER_PATH =
            NEED_LIST_PATH + "/{idNeed}/sollecito";

    private final SollecitoRisorseMancantiService sollecitoService;

    public MessaggiControl(final SollecitoRisorseMancantiService sollecitoService) {
        this.sollecitoService = sollecitoService;
    }

    @PostMapping(NEED_REMINDER_PATH)
    public String inviaSolleciti(
            @PathVariable("idNeed") final long idNeed,
            final Authentication authentication,
            final RedirectAttributes redirectAttributes) {
        try {
            final EsitoInvioSollecito esito = sollecitoService.inviaSolleciti(
                    idNeed,
                    authentication.getName());
            if (esito.destinatari() == 0) {
                redirectAttributes.addFlashAttribute(
                        "messaggio",
                        "Nessun volontario idoneo disponibile per questo Need.");
            } else if (esito.inviati() == esito.destinatari()) {
                redirectAttributes.addFlashAttribute(
                        "messaggio",
                        "Solleciti inviati a "
                                + esito.inviati()
                                + " volontari.");
            } else {
                redirectAttributes.addFlashAttribute(
                        "errore",
                        "Solleciti inviati a "
                                + esito.inviati()
                                + " volontari su "
                                + esito.destinatari()
                                + "; alcuni invii non sono riusciti.");
            }
        } catch (SollecitoException exception) {
            redirectAttributes.addFlashAttribute("errore", exception.getMessage());
        } catch (DataAccessException | TransactionException
                 | IllegalStateException | IllegalArgumentException exception) {
            LOGGER.error(
                    "Errore durante l'invio dei solleciti per il Need {}.",
                    idNeed,
                    exception);
            redirectAttributes.addFlashAttribute(
                    "errore",
                    "Non è stato possibile elaborare i solleciti. Riprova più tardi.");
        }
        return "redirect:" + NEED_LIST_PATH;
    }

    @ExceptionHandler(AccessDeniedException.class)
    public ResponseEntity<Void> accessoNegato() {
        return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
    }
}
