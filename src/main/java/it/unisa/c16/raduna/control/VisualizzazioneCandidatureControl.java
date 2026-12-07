package it.unisa.c16.raduna.control;

import it.unisa.c16.raduna.model.PaginaCandidatureNeed;
import it.unisa.c16.raduna.service.VisualizzazioneCandidatureService;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.server.ResponseStatusException;

@Controller
public class VisualizzazioneCandidatureControl {

    private static final String CANDIDATURE_PATH =
            "/pubblico-amministratore/needs/{idNeed}/candidature";
    private static final String CANDIDATURE_VIEW = "candidature-need";

    private final VisualizzazioneCandidatureService service;

    public VisualizzazioneCandidatureControl(
            final VisualizzazioneCandidatureService service) {
        this.service = service;
    }

    @GetMapping(CANDIDATURE_PATH)
    public String mostraCandidature(
            @PathVariable("idNeed") final long idNeed,
            final Authentication authentication,
            final Model model) {
        final PaginaCandidatureNeed pagina = service.visualizzaCandidature(
                idNeed, authentication.getName())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Need non trovato."));
        model.addAttribute("need", pagina.need());
        model.addAttribute("candidature", pagina.candidature());
        return CANDIDATURE_VIEW;
    }
}
