package it.unisa.c16.raduna.control;

import it.unisa.c16.raduna.service.ScoreboardService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ScoreboardControl {

    private final ScoreboardService service;

    public ScoreboardControl(final ScoreboardService service) {
        this.service = service;
    }

    @GetMapping("/volontario/scoreboard")
    public String mostraScoreboard(final Model model) {
        model.addAttribute("classifica", service.visualizzaScoreboard());
        return "scoreboard";
    }
}
