package it.unisa.c16.raduna.control;

import it.unisa.c16.raduna.service.VisualizzazioneAvvisiService;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Controller;
import org.springframework.transaction.TransactionException;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class VisualizzazioneAvvisiControl {

    private static final Logger LOGGER =
            LoggerFactory.getLogger(VisualizzazioneAvvisiControl.class);
    private static final String VIEW_NAME = "avvisi";
    private static final String AVVISI_PATH = "/volontario/avvisi";
    private static final String LOAD_ERROR =
            "Non è stato possibile caricare gli avvisi. Riprova più tardi.";

    private final VisualizzazioneAvvisiService service;

    public VisualizzazioneAvvisiControl(final VisualizzazioneAvvisiService service) {
        this.service = service;
    }

    @GetMapping(AVVISI_PATH)
    public String mostraAvvisi(final Model model) {
        model.addAttribute("avvisi", List.of());
        model.addAttribute("avvisiDisponibili", false);
        try {
            model.addAttribute("avvisi", service.visualizzaAvvisi());
            model.addAttribute("avvisiDisponibili", true);
        } catch (DataAccessException | TransactionException exception) {
            LOGGER.error(
                    "Errore database durante il caricamento degli avvisi ({}).",
                    exception.getClass().getSimpleName());
            model.addAttribute("errore", LOAD_ERROR);
        }
        return VIEW_NAME;
    }
}
