package it.unisa.c16.raduna.control;

import it.unisa.c16.raduna.service.VisualizzazioneNeedEnteService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class VisualizzazioneNeedEnteControl {

    private static final String NEED_LIST_PATH = "/pubblico-amministratore/needs";
    private static final String NEED_LIST_VIEW = "need-pubblicati";

    private final VisualizzazioneNeedEnteService service;

    public VisualizzazioneNeedEnteControl(final VisualizzazioneNeedEnteService service) {
        this.service = service;
    }

    @GetMapping(NEED_LIST_PATH)
    public String mostraNeedPubblicati(final Model model, final Authentication authentication) {
        model.addAttribute(
                "needs",
                service.visualizzaNeedPubblicati(authentication.getName()));
        return NEED_LIST_VIEW;
    }

    @ExceptionHandler(AccessDeniedException.class)
    public ResponseEntity<Void> accessoNegato() {
        return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
    }
}
