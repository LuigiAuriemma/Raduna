package it.unisa.c16.raduna.control;

import it.unisa.c16.raduna.service.VisualizzazioneNeedService;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.transaction.TransactionException;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class VisualizzazioneNeedControl {

    private static final Logger LOGGER =
            LoggerFactory.getLogger(VisualizzazioneNeedControl.class);
    private static final String NEED_LIST_PATH = "/volontario/needs";
    private static final String NEED_LIST_VIEW = "lista-need";
    private static final String DATA_ERROR_MESSAGE =
            "Non è stato possibile recuperare i Need. Riprova più tardi.";

    private final VisualizzazioneNeedService service;

    public VisualizzazioneNeedControl(final VisualizzazioneNeedService service) {
        this.service = service;
    }

    @GetMapping(NEED_LIST_PATH)
    public String mostraNeedAperti(
            final Model model,
            final Authentication authentication) {
        try {
            model.addAttribute(
                    "needs",
                    service.visualizzaNeedAperti(authentication.getName()));
            model.addAttribute("needsDisponibili", true);
        } catch (DataAccessException | TransactionException exception) {
            LOGGER.error(
                    "Errore durante il recupero dei Need ({}).",
                    exception.getClass().getSimpleName());
            model.addAttribute("needs", List.of());
            model.addAttribute("needsDisponibili", false);
            model.addAttribute("errore", DATA_ERROR_MESSAGE);
        }
        return NEED_LIST_VIEW;
    }
}
