package it.unisa.c16.raduna.control;

import it.unisa.c16.raduna.model.DettaglioIncarico;
import it.unisa.c16.raduna.service.NotificaAssegnazioneService;
import java.util.ArrayList;
import java.util.List;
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
        model.addAttribute("indirizzoFormattato", formattaIndirizzo(incarico));
        return INCARICO_VIEW;
    }

    private String formattaIndirizzo(final DettaglioIncarico incarico) {
        final List<String> partiIndirizzo = new ArrayList<>();
        aggiungiSePresente(partiIndirizzo, incarico.indirizzoIntervento());
        aggiungiSePresente(partiIndirizzo, incarico.cap());
        aggiungiSePresente(partiIndirizzo, incarico.localita());
        return String.join(", ", partiIndirizzo);
    }

    private void aggiungiSePresente(final List<String> parti, final String valore) {
        if (valore != null && !valore.isBlank()) {
            parti.add(valore);
        }
    }
}
