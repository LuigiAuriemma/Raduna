package it.unisa.c16.raduna.control;

import it.unisa.c16.raduna.model.DettaglioPartecipazione;
import it.unisa.c16.raduna.model.RiepilogoPartecipazioni;
import it.unisa.c16.raduna.service.AnnullamentoPartecipazioneException;
import it.unisa.c16.raduna.service.VisualizzazionePartecipazioniService;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.transaction.TransactionException;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class VisualizzazionePartecipazioniControl {

    private static final Logger LOGGER =
            LoggerFactory.getLogger(VisualizzazionePartecipazioniControl.class);
    private static final String VIEW_NAME = "partecipazioni";
    private static final String PATH = "/volontario/partecipazioni";
    private static final String NEED_DETAILS_VIEW = "dettagli-need";
    private static final String DATA_ERROR_MESSAGE =
            "Non è stato possibile recuperare le partecipazioni. Riprova più tardi.";
    private static final String PARTICIPATION_DETAILS_ERROR_MESSAGE =
            "Non è stato possibile recuperare i dettagli della partecipazione.";
    private static final String CANCELLATION_ERROR_MESSAGE =
            "La partecipazione non è stata annullata. Riprova più tardi.";

    private final VisualizzazionePartecipazioniService service;

    public VisualizzazionePartecipazioniControl(
            final VisualizzazionePartecipazioniService service) {
        this.service = service;
    }

    @GetMapping(PATH)
    public String mostraPartecipazioni(
            final Authentication authentication,
            final Model model) {
        try {
            model.addAttribute(
                    "riepilogo",
                    service.visualizzaPartecipazioni(authentication.getName()));
            model.addAttribute("partecipazioniDisponibili", true);
        } catch (DataAccessException | TransactionException | IllegalStateException exception) {
            LOGGER.error("Errore durante il recupero delle partecipazioni.", exception);
            model.addAttribute(
                    "riepilogo",
                    new RiepilogoPartecipazioni(List.of(), List.of()));
            model.addAttribute("partecipazioniDisponibili", false);
            model.addAttribute("errore", DATA_ERROR_MESSAGE);
        }
        return VIEW_NAME;
    }

    @GetMapping(PATH + "/{idCandidatura}/dettaglio")
    public String mostraDettaglioPartecipazione(
            @PathVariable("idCandidatura") final long idCandidatura,
            final Authentication authentication,
            final Model model) {
        final DettaglioPartecipazione partecipazione;
        try {
            partecipazione = service.visualizzaDettaglioPartecipazione(
                            idCandidatura,
                            authentication.getName())
                    .orElseThrow(() -> new ResponseStatusException(
                            HttpStatus.NOT_FOUND,
                            "Partecipazione non trovata."));
        } catch (DataAccessException | TransactionException | IllegalStateException exception) {
            LOGGER.error(
                    "Errore durante il recupero del dettaglio della partecipazione.",
                    exception);
            throw new ResponseStatusException(
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    PARTICIPATION_DETAILS_ERROR_MESSAGE,
                    exception);
        }

        model.addAttribute("need", partecipazione.need());
        model.addAttribute("partecipazione", partecipazione);
        return NEED_DETAILS_VIEW;
    }

    @PostMapping(PATH + "/{idCandidatura}/annulla")
    public String annullaPartecipazione(
            @PathVariable("idCandidatura") final long idCandidatura,
            final Authentication authentication,
            final RedirectAttributes redirectAttributes) {
        final String dettaglioPath = "redirect:" + PATH
                + "/" + idCandidatura + "/dettaglio";
        try {
            if (!service.annullaPartecipazione(idCandidatura, authentication.getName())) {
                throw new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Partecipazione non trovata.");
            }
            redirectAttributes.addFlashAttribute(
                    "messaggio", "Partecipazione annullata correttamente.");
        } catch (AnnullamentoPartecipazioneException exception) {
            redirectAttributes.addFlashAttribute("errore", exception.getMessage());
        } catch (IllegalStateException exception) {
            LOGGER.error(
                    "Stato non valido durante l'annullamento della partecipazione {}.",
                    idCandidatura,
                    exception);
            redirectAttributes.addFlashAttribute("errore", CANCELLATION_ERROR_MESSAGE);
        } catch (DataAccessException | TransactionException exception) {
            LOGGER.error(
                    "Errore durante l'annullamento della partecipazione {}.",
                    idCandidatura,
                    exception);
            redirectAttributes.addFlashAttribute("errore", CANCELLATION_ERROR_MESSAGE);
        }
        return dettaglioPath;
    }
}
