package it.unisa.c16.raduna.control;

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
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import it.unisa.c16.raduna.service.ChiusuraNeedException;
import it.unisa.c16.raduna.service.ChiusuraNeedService;
import it.unisa.c16.raduna.service.GravitaInattesaException;
import it.unisa.c16.raduna.service.VisualizzazioneNeedEnteService;

@Controller
public class VisualizzazioneNeedEnteControl {

    private static final Logger LOGGER =
            LoggerFactory.getLogger(VisualizzazioneNeedEnteControl.class);
    private static final String NEED_LIST_PATH = "/pubblico-amministratore/needs";
    private static final String NEED_LIST_VIEW = "need-pubblicati";
    private static final String NEED_CLOSURE_PATH =
            "/pubblico-amministratore/needs/{idNeed}/chiudi";

    private final VisualizzazioneNeedEnteService service;
    private final ChiusuraNeedService chiusuraNeedService;

    public VisualizzazioneNeedEnteControl(
            final VisualizzazioneNeedEnteService service,
            final ChiusuraNeedService chiusuraNeedService) {
        this.service = service;
        this.chiusuraNeedService = chiusuraNeedService;
    }

    @GetMapping(NEED_LIST_PATH)
    public String mostraNeedPubblicati(final Model model, final Authentication authentication) {
        model.addAttribute(
                "needs",
                service.visualizzaNeedPubblicati(authentication.getName()));
        return NEED_LIST_VIEW;
    }

    @PostMapping(NEED_CLOSURE_PATH)
    public String chiudiNeed(
            @PathVariable("idNeed") final long idNeed,
            final Authentication authentication,
            final RedirectAttributes redirectAttributes) {
        try {
            chiusuraNeedService.chiudiNeed(
                    idNeed,
                    authentication.getName());
            redirectAttributes.addFlashAttribute(
                    "messaggio", "Need chiuso correttamente.");
        } catch (ChiusuraNeedException exception) {
            redirectAttributes.addFlashAttribute("errore", exception.getMessage());
            redirectAttributes.addFlashAttribute(
                    "volontariSenzaCheckout",
                    exception.getVolontariSenzaCheckout());
<<<<<<< Updated upstream
=======
            redirectAttributes.addFlashAttribute(
                    "candidatureSenzaCheckout",
                    exception.getCandidatureSenzaCheckout());
            redirectAttributes.addFlashAttribute("idNeedCheckOut", idNeed);
        } catch (GravitaInattesaException exception) {
            LOGGER.error("Gravità inattesa per il Need {}.", idNeed, exception);
            redirectAttributes.addFlashAttribute(
                    "errore",
                    "Il Need non è stato chiuso: il valore della gravità è inatteso.");
>>>>>>> Stashed changes
        } catch (DataAccessException | TransactionException
                 | IllegalStateException | IllegalArgumentException exception) {
            LOGGER.error("Errore durante la chiusura del Need {}.", idNeed, exception);
            redirectAttributes.addFlashAttribute(
                    "errore",
                    "Il Need non è stato chiuso e mantiene lo stato precedente.");
        }
        return "redirect:" + NEED_LIST_PATH;
    }

    @ExceptionHandler(AccessDeniedException.class)
    public ResponseEntity<Void> accessoNegato() {
        return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
    }
}
