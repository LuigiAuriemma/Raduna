package it.unisa.c16.raduna.control;

import it.unisa.c16.raduna.model.PaginaCandidatureNeed;
import it.unisa.c16.raduna.service.AssegnazioneVolontariException;
import it.unisa.c16.raduna.service.AssegnazioneVolontariService;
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
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class AssegnazioneVolontariControl {

    private static final Logger LOGGER =
            LoggerFactory.getLogger(AssegnazioneVolontariControl.class);
    private static final String BASE_PATH =
            "/pubblico-amministratore/needs/{idNeed}/candidature";

    private final AssegnazioneVolontariService service;

    public AssegnazioneVolontariControl(
            final AssegnazioneVolontariService service) {
        this.service = service;
    }

    @PostMapping(BASE_PATH + "/assegnazione/anteprima")
    public String mostraAnteprima(
            @PathVariable("idNeed") final long idNeed,
            @RequestParam(name = "idCandidature", required = false)
            final List<Long> idCandidature,
            final Authentication authentication,
            final Model model,
            final RedirectAttributes redirectAttributes) {
        try {
            final PaginaCandidatureNeed riepilogo =
                    service.preparaAssegnazione(
                            idNeed, authentication.getName(), idCandidature);
            model.addAttribute("riepilogo", riepilogo);
            model.addAttribute("idNeed", idNeed);
            return "conferma-assegnazione";
        } catch (AssegnazioneVolontariException exception) {
            if (exception.isNotFound()) {
                throw new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Need non trovato.");
            }
            redirectAttributes.addFlashAttribute(
                    "errore", exception.getMessage());
            return "redirect:" + pathFor(idNeed);
        } catch (DataAccessException | TransactionException exception) {
            LOGGER.error(
                    "Errore tecnico durante la preparazione dell'assegnazione "
                            + "al Need {}.",
                    idNeed,
                    exception);
            redirectAttributes.addFlashAttribute(
                    "errore",
                    "Non è stato possibile preparare l'assegnazione a causa "
                            + "di un errore di accesso ai dati.");
            return "redirect:" + pathFor(idNeed);
        }
    }

    @PostMapping(BASE_PATH + "/assegnazione/conferma")
    public String conferma(
            @PathVariable("idNeed") final long idNeed,
            @RequestParam(name = "idCandidature", required = false)
            final List<Long> idCandidature,
            final Authentication authentication,
            final RedirectAttributes redirectAttributes) {
        try {
            final int assegnati = service.confermaAssegnazione(
                    idNeed, authentication.getName(), idCandidature);
            redirectAttributes.addFlashAttribute(
                    "messaggio",
                    assegnati == 1
                            ? "1 volontario assegnato al Need."
                            : assegnati + " volontari assegnati al Need.");
        } catch (AssegnazioneVolontariException exception) {
            if (exception.isNotFound()) {
                throw new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Need non trovato.");
            }
            redirectAttributes.addFlashAttribute(
                    "errore", exception.getMessage());
        } catch (DataAccessException | TransactionException exception) {
            LOGGER.error(
                    "Errore tecnico durante l'assegnazione delle candidature "
                            + "al Need {}.",
                    idNeed,
                    exception);
            redirectAttributes.addFlashAttribute(
                    "errore",
                    "Le candidature non sono state assegnate a causa di "
                            + "un errore di salvataggio.");
        }
        return "redirect:" + pathFor(idNeed);
    }

    @ExceptionHandler(AccessDeniedException.class)
    public ResponseEntity<Void> accessoNegato() {
        return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
    }

    private String pathFor(final long idNeed) {
        return BASE_PATH.replace("{idNeed}", Long.toString(idNeed));
    }
}
