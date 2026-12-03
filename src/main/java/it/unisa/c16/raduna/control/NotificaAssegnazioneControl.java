package it.unisa.c16.raduna.control;

import it.unisa.c16.raduna.model.DettaglioIncarico;
import it.unisa.c16.raduna.service.NotificaAssegnazioneService;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.server.ResponseStatusException;

@Controller
public class NotificaAssegnazioneControl {

    private static final String INCARICO_VIEW = "incarico";
    private static final String INCARICO_PATH =
            "/volontario/partecipazioni/{idCandidatura}";

    private final NotificaAssegnazioneService service;

    public NotificaAssegnazioneControl(final NotificaAssegnazioneService service) {
        this.service = service;
    }

    @GetMapping(INCARICO_PATH)
    public String mostraIncarico(
            @PathVariable("idCandidatura") final long idCandidatura,
            final Authentication authentication,
            final Model model) {
        final String emailVolontario =
                authentication == null ? null : authentication.getName();
        final DettaglioIncarico incarico = service
                .recuperaDettaglioIncarico(idCandidatura, emailVolontario)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Incarico non trovato."));

        model.addAttribute("incarico", incarico);
        return INCARICO_VIEW;
    }
}
