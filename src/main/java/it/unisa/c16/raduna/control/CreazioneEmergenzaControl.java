package it.unisa.c16.raduna.control;

import it.unisa.c16.raduna.service.CreazioneEmergenzaException;
import it.unisa.c16.raduna.service.CreazioneEmergenzaService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class CreazioneEmergenzaControl {

    private static final String CREATION_VIEW = "creazione-emergenza";
    private static final String CREATION_PATH = "/pubblico-amministratore/emergenze/nuova";

    private final CreazioneEmergenzaService service;

    public CreazioneEmergenzaControl(CreazioneEmergenzaService service) {
        this.service = service;
    }

    @GetMapping(CREATION_PATH)
    public String mostraForm(
            @ModelAttribute("form") CreazioneEmergenzaForm form,
            Model model,
            Authentication authentication) {
        service.verificaPubblicoAmministratore(authentication.getName());
        model.addAttribute("categorie", service.categorieDisponibili());
        return CREATION_VIEW;
    }

    @PostMapping(CREATION_PATH)
    public String crea(
            @ModelAttribute("form") CreazioneEmergenzaForm form,
            Authentication authentication,
            Model model,
            RedirectAttributes redirectAttributes) {
        try {
            service.crea(
                    authentication.getName(),
                    form.getNome(),
                    form.getAreaGeografica(),
                    form.getDataInizio(),
                    form.getNomeCategoria());
            redirectAttributes.addFlashAttribute(
                    "messaggio", "Emergenza creata correttamente.");
            return "redirect:" + CREATION_PATH;
        } catch (CreazioneEmergenzaException exception) {
            model.addAttribute("errore", exception.getMessage());
            model.addAttribute("campoErrore", exception.getCampo());
            model.addAttribute("categorie", service.categorieDisponibili());
            return CREATION_VIEW;
        }
    }

    @ExceptionHandler(AccessDeniedException.class)
    public ResponseEntity<Void> accessoNegato() {
        return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
    }
}
