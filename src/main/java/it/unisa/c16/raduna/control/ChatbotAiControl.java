package it.unisa.c16.raduna.control;

import it.unisa.c16.raduna.model.NeedOpzioneChatbot;
import it.unisa.c16.raduna.service.ChatbotAiException;
import it.unisa.c16.raduna.service.ChatbotAiService;
import it.unisa.c16.raduna.service.ChatbotRisposta;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Controller;
import org.springframework.transaction.TransactionException;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class ChatbotAiControl implements GestioneIAControl {

    private static final Logger LOGGER =
            LoggerFactory.getLogger(ChatbotAiControl.class);
    private static final String CHATBOT_PATH = "/volontario/chatbot";
    private static final String CHATBOT_VIEW = "chatbot";
    private static final String NEEDS_ERROR_MESSAGE =
            "Non è stato possibile aggiornare l'elenco dei Need aperti.";
    private static final String REQUEST_ERROR_MESSAGE =
            "Non è stato possibile elaborare la richiesta. Riprova più tardi.";

    private final ChatbotAiService service;

    public ChatbotAiControl(final ChatbotAiService service) {
        this.service = service;
    }

    @Override
    @GetMapping(CHATBOT_PATH)
    public String mostraChatbot(
            @ModelAttribute("form") final ChatbotForm form,
            final Model model) {
        inizializzaModello(model);
        caricaNeedAperti(model);
        return CHATBOT_VIEW;
    }

    @Override
    @PostMapping(CHATBOT_PATH)
    public String inviaDomanda(
            @ModelAttribute("form") final ChatbotForm form,
            final BindingResult bindingResult,
            final Model model) {
        inizializzaModello(model);
        caricaNeedAperti(model);
        if (bindingResult.hasFieldErrors("idNeed")) {
            model.addAttribute(
                    "errore",
                    "Seleziona un Need aperto valido oppure nessun Need specifico.");
            model.addAttribute("campoErrore", "idNeed");
            caricaNeedAperti(model);
            return CHATBOT_VIEW;
        }
        try {
            final ChatbotRisposta risposta =
                    service.rispondi(form.getDomanda(), form.getIdNeed());
            model.addAttribute("risposta", risposta.testo());
            model.addAttribute("rispostaDiRiserva", risposta.diRiserva());
        } catch (ChatbotAiException exception) {
            model.addAttribute("errore", exception.getMessage());
            model.addAttribute("campoErrore", exception.getCampo());
            if ("idNeed".equals(exception.getCampo())) {
                form.setIdNeed(null);
            }
            caricaNeedAperti(model);
        } catch (DataAccessException | TransactionException exception) {
            registraErroreTecnico("elaborazione della domanda", exception);
            model.addAttribute("errore", REQUEST_ERROR_MESSAGE);
            model.addAttribute("erroreTecnico", true);
        }
        return CHATBOT_VIEW;
    }

    private void inizializzaModello(final Model model) {
        model.addAttribute("needs", List.of());
        model.addAttribute("needsDisponibili", false);
        model.addAttribute("erroreTecnico", false);
    }

    private void caricaNeedAperti(final Model model) {
        try {
            final List<NeedOpzioneChatbot> needs = service.needAperti();
            model.addAttribute("needs", needs);
            model.addAttribute("needsDisponibili", true);
        } catch (DataAccessException | TransactionException exception) {
            registraErroreTecnico("recupero dei Need aperti", exception);
            model.addAttribute("needs", List.of());
            model.addAttribute("needsDisponibili", false);
            model.addAttribute("erroreNeed", NEEDS_ERROR_MESSAGE);
        }
    }

    private void registraErroreTecnico(
            final String fase,
            final RuntimeException exception) {
        LOGGER.error(
                "Errore durante {} ({}).",
                fase,
                exception.getClass().getSimpleName());
    }
}
