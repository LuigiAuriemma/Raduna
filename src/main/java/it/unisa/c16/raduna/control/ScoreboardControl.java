package it.unisa.c16.raduna.control;

import it.unisa.c16.raduna.service.FiltroScoreboardException;
import it.unisa.c16.raduna.service.ScoreboardService;
import java.util.List;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class ScoreboardControl {

    private static final String SCOREBOARD_VIEW = "scoreboard";
    private static final String SCOREBOARD_PATH = "/volontario/scoreboard";

    private final ScoreboardService service;

    public ScoreboardControl(final ScoreboardService service) {
        this.service = service;
    }

    @GetMapping(SCOREBOARD_PATH)
    public String mostraScoreboard(
            @RequestParam(name = "mostraFiltro", defaultValue = "false")
                    final boolean mostraFiltro,
            final Model model) {
        return mostraClassificaGenerale(model, mostraFiltro);
    }

    @GetMapping(SCOREBOARD_PATH + "/filtro")
    public String filtraScoreboard(
            @RequestParam(name = "azione", required = false) final String azione,
            @RequestParam(name = "categoria", required = false) final String categoria,
            final Model model) {
        if ("Annulla".equalsIgnoreCase(azione)) {
            return mostraClassificaGenerale(model, false);
        }

        final String categoriaNormalizzata = categoria == null ? "" : categoria.trim();
        try {
            model.addAttribute(
                    "classifica",
                    service.filtraScoreboardPerCategoria(categoriaNormalizzata));
            model.addAttribute("classificaDisponibile", true);
            model.addAttribute("mostraFiltro", false);
            model.addAttribute("filtroAttivo", true);
            model.addAttribute("categoriaSelezionata", categoriaNormalizzata);
        } catch (FiltroScoreboardException exception) {
            model.addAttribute("classifica", service.visualizzaScoreboard());
            model.addAttribute("classificaDisponibile", true);
            model.addAttribute("mostraFiltro", true);
            model.addAttribute("filtroAttivo", false);
            model.addAttribute("categorie", service.categorieDisponibili());
            model.addAttribute("categoriaSelezionata", categoriaNormalizzata);
            model.addAttribute("campoErrore", "categoria");
            model.addAttribute("errore", exception.getMessage());
        } catch (DataAccessException exception) {
            return mostraErroreTecnico(model);
        }
        return SCOREBOARD_VIEW;
    }

    private String mostraClassificaGenerale(
            final Model model,
            final boolean mostraFiltro) {
        model.addAttribute("classifica", service.visualizzaScoreboard());
        model.addAttribute("classificaDisponibile", true);
        model.addAttribute("mostraFiltro", mostraFiltro);
        model.addAttribute("filtroAttivo", false);
        if (mostraFiltro) {
            model.addAttribute("categorie", service.categorieDisponibili());
        }
        return SCOREBOARD_VIEW;
    }

    private String mostraErroreTecnico(final Model model) {
        model.addAttribute(
                "errore",
                "Errore durante il recupero dei punteggi. Riprova più tardi.");
        model.addAttribute("mostraFiltro", false);
        model.addAttribute("filtroAttivo", false);
        try {
            model.addAttribute("classifica", service.visualizzaScoreboard());
            model.addAttribute("classificaDisponibile", true);
        } catch (DataAccessException exception) {
            model.addAttribute("classifica", List.of());
            model.addAttribute("classificaDisponibile", false);
            model.addAttribute(
                    "errore",
                    "Errore durante il recupero dei punteggi. "
                            + "Anche la classifica generale non è disponibile.");
        }
        return SCOREBOARD_VIEW;
    }
}
