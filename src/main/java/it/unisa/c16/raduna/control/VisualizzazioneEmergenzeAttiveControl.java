package it.unisa.c16.raduna.control;

import it.unisa.c16.raduna.service.VisualizzazioneEmergenzeAttiveService;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class VisualizzazioneEmergenzeAttiveControl {

    private static final Logger LOGGER =
            LoggerFactory.getLogger(VisualizzazioneEmergenzeAttiveControl.class);
    private static final String VIEW_NAME = "emergenze-attive";
    private static final String EMERGENZE_ATTIVE_PATH = "/volontario/emergenze-attive";

    private final VisualizzazioneEmergenzeAttiveService service;

    public VisualizzazioneEmergenzeAttiveControl(
            final VisualizzazioneEmergenzeAttiveService service) {
        this.service = service;
    }

    @GetMapping(EMERGENZE_ATTIVE_PATH)
    public String mostraEmergenzeAttive(final Model model) {
        try {
            model.addAttribute("emergenze", service.visualizzaEmergenzeAttive());
            model.addAttribute("emergenzeDisponibili", true);
        } catch (DataAccessException exception) {
            LOGGER.error("Errore durante il recupero delle emergenze attive.", exception);
            model.addAttribute("emergenze", List.of());
            model.addAttribute("emergenzeDisponibili", false);
            model.addAttribute(
                    "errore",
                    "Errore durante il recupero delle emergenze attive. Riprova più tardi.");
        }
        return VIEW_NAME;
    }
}
