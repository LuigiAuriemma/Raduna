package it.unisa.c16.raduna.control;

import it.unisa.c16.raduna.model.MessaggioChatbot;
import it.unisa.c16.raduna.model.NeedOpzioneChatbot;
import it.unisa.c16.raduna.service.ChatbotAiException;
import it.unisa.c16.raduna.service.ChatbotAiService;
import it.unisa.c16.raduna.service.ChatbotRisposta;
import jakarta.servlet.http.HttpSession;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.transaction.TransactionException;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class ChatbotAiControl implements GestioneIAControl {

    private static final Logger LOGGER =
            LoggerFactory.getLogger(ChatbotAiControl.class);
    private static final String CHATBOT_PATH = "/volontario/chatbot";
    private static final String CHATBOT_MESSAGES_PATH = "/volontario/chatbot/messaggi";
    private static final String CHATBOT_VIEW = "chatbot";
    private static final String SESSION_HISTORY_KEY = "raduna.chatbot.cronologia";
    private static final String SESSION_USER_KEY = "raduna.chatbot.utente";
    private static final int MAX_HISTORY_MESSAGES = 50;
    private static final String ROLE_USER = "utente";
    private static final String ROLE_ASSISTANT = "assistente";
    private static final String INVALID_NEED_MESSAGE =
            "Seleziona un Need disponibile valido oppure nessun Need specifico.";
    private static final String NEEDS_ERROR_MESSAGE =
            "Non è stato possibile aggiornare l'elenco dei Need disponibili.";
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
            final Model model,
            final HttpSession session,
            final Authentication authentication) {
        final String emailVolontario = emailVolontario(authentication);
        inizializzaModello(model, session, authentication);
        caricaNeedDisponibili(model, emailVolontario);
        return CHATBOT_VIEW;
    }

    @Override
    @PostMapping(CHATBOT_PATH)
    public String inviaDomanda(
            @ModelAttribute("form") final ChatbotForm form,
            final BindingResult bindingResult,
            final Model model,
            final HttpSession session,
            final Authentication authentication) {
        final String emailVolontario = emailVolontario(authentication);
        inizializzaModello(model, session, authentication);
        final List<NeedOpzioneChatbot> needs =
                caricaNeedDisponibili(model, emailVolontario);
        if (bindingResult.hasFieldErrors("idNeed")) {
            model.addAttribute("errore", INVALID_NEED_MESSAGE);
            model.addAttribute("campoErrore", "idNeed");
            return CHATBOT_VIEW;
        }
        try {
            final ChatbotRisposta risposta =
                    service.rispondi(
                            form.getDomanda(),
                            form.getIdNeed(),
                            emailVolontario,
                            recuperaCronologiaPerModello(session, authentication));
            final String nomeNeed = risolviNomeNeed(form.getIdNeed(), needs);
            final MessaggioChatbot messaggioUtente = new MessaggioChatbot(
                    ROLE_USER,
                    normalizzaDomanda(form.getDomanda()),
                    nomeNeed,
                    false);
            final MessaggioChatbot messaggioAssistente = new MessaggioChatbot(
                    ROLE_ASSISTANT,
                    risposta.testo(),
                    null,
                    risposta.diRiserva());
            aggiungiScambio(session, authentication, messaggioUtente, messaggioAssistente);
            form.setDomanda("");
            model.addAttribute("cronologia", recuperaCronologia(session, authentication));
            model.addAttribute("risposta", risposta.testo());
            model.addAttribute("rispostaDiRiserva", risposta.diRiserva());
        } catch (ChatbotAiException exception) {
            model.addAttribute("errore", exception.getMessage());
            model.addAttribute("campoErrore", exception.getCampo());
            if ("idNeed".equals(exception.getCampo())) {
                form.setIdNeed(null);
            }
            caricaNeedDisponibili(model, emailVolontario);
        } catch (DataAccessException | TransactionException exception) {
            registraErroreTecnico("elaborazione della domanda", exception);
            model.addAttribute("errore", REQUEST_ERROR_MESSAGE);
            model.addAttribute("erroreTecnico", true);
        }
        return CHATBOT_VIEW;
    }

    @PostMapping(
            value = CHATBOT_MESSAGES_PATH,
            consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE)
    @ResponseBody
    public ResponseEntity<ChatbotMessaggioResponse> inviaMessaggioAsincrono(
            @RequestBody final ChatbotMessaggioRequest request,
            final HttpSession session,
            final Authentication authentication) {
        final String emailVolontario = emailVolontario(authentication);
        try {
            final ChatbotRisposta risposta =
                    service.rispondi(
                            request.domanda(),
                            request.idNeed(),
                            emailVolontario,
                            recuperaCronologiaPerModello(session, authentication));
            final String nomeNeed = request.idNeed() == null
                    ? null
                    : risolviNomeNeed(
                            request.idNeed(),
                            caricaNeedDisponibiliSicuri(emailVolontario));
            final MessaggioChatbot messaggioUtente = new MessaggioChatbot(
                    ROLE_USER,
                    normalizzaDomanda(request.domanda()),
                    nomeNeed,
                    false);
            final MessaggioChatbot messaggioAssistente = new MessaggioChatbot(
                    ROLE_ASSISTANT,
                    risposta.testo(),
                    null,
                    risposta.diRiserva());
            aggiungiScambio(session, authentication, messaggioUtente, messaggioAssistente);
            return ResponseEntity.ok(
                    ChatbotMessaggioResponse.ok(messaggioUtente, messaggioAssistente));
        } catch (ChatbotAiException exception) {
            final List<NeedOpzioneChatbot> needs = "idNeed".equals(exception.getCampo())
                    ? caricaNeedDisponibiliSicuri(emailVolontario)
                    : null;
            return ResponseEntity.badRequest().body(
                    ChatbotMessaggioResponse.errore(
                            exception.getMessage(), exception.getCampo(), needs));
        } catch (DataAccessException | TransactionException exception) {
            registraErroreTecnico("elaborazione della domanda", exception);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(
                    ChatbotMessaggioResponse.errore(REQUEST_ERROR_MESSAGE, null, null));
        }
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    @ResponseBody
    public ResponseEntity<ChatbotMessaggioResponse> gestisciRichiestaNonLeggibile(
            final Authentication authentication) {
        final String emailVolontario = emailVolontario(authentication);
        return ResponseEntity.badRequest().body(
                ChatbotMessaggioResponse.errore(
                        INVALID_NEED_MESSAGE,
                        "idNeed",
                        caricaNeedDisponibiliSicuri(emailVolontario)));
    }

    private void inizializzaModello(
            final Model model,
            final HttpSession session,
            final Authentication authentication) {
        model.addAttribute("needs", List.of());
        model.addAttribute("needsDisponibili", false);
        model.addAttribute("erroreTecnico", false);
        model.addAttribute("cronologia", recuperaCronologia(session, authentication));
    }

    private List<NeedOpzioneChatbot> caricaNeedDisponibili(
            final Model model,
            final String emailVolontario) {
        try {
            final List<NeedOpzioneChatbot> needs =
                    service.needDisponibili(emailVolontario);
            model.addAttribute("needs", needs);
            model.addAttribute("needsDisponibili", true);
            return needs;
        } catch (DataAccessException | TransactionException exception) {
            registraErroreTecnico("recupero dei Need disponibili", exception);
            model.addAttribute("needs", List.of());
            model.addAttribute("needsDisponibili", false);
            model.addAttribute("erroreNeed", NEEDS_ERROR_MESSAGE);
            return List.of();
        }
    }

    private List<NeedOpzioneChatbot> caricaNeedDisponibiliSicuri(
            final String emailVolontario) {
        try {
            return service.needDisponibili(emailVolontario);
        } catch (DataAccessException | TransactionException exception) {
            registraErroreTecnico("recupero dei Need disponibili", exception);
            return null;
        }
    }

    private List<MessaggioChatbot> recuperaCronologia(
            final HttpSession session,
            final Authentication authentication) {
        final String utenteCorrente = nomeUtente(authentication);
        synchronized (session) {
            final String utenteSessione =
                    (String) session.getAttribute(SESSION_USER_KEY);
            if (!Objects.equals(utenteCorrente, utenteSessione)) {
                session.setAttribute(SESSION_USER_KEY, utenteCorrente);
                session.setAttribute(SESSION_HISTORY_KEY, new ArrayList<MessaggioChatbot>());
                return List.of();
            }
            final Object attr = session.getAttribute(SESSION_HISTORY_KEY);
            if (!(attr instanceof List<?> lista)) {
                session.setAttribute(SESSION_HISTORY_KEY, new ArrayList<MessaggioChatbot>());
                return List.of();
            }
            final List<MessaggioChatbot> cronologia = new ArrayList<>();
            for (Object messaggio : lista) {
                if (messaggio instanceof MessaggioChatbot messaggioChatbot) {
                    cronologia.add(messaggioChatbot);
                }
            }
            return List.copyOf(cronologia);
        }
    }

    private void aggiungiScambio(
            final HttpSession session,
            final Authentication authentication,
            final MessaggioChatbot messaggioUtente,
            final MessaggioChatbot messaggioAssistente) {
        final String utenteCorrente = nomeUtente(authentication);
        synchronized (session) {
            final String utenteSessione =
                    (String) session.getAttribute(SESSION_USER_KEY);
            final List<MessaggioChatbot> cronologia;
            if (!Objects.equals(utenteCorrente, utenteSessione)
                    || !(session.getAttribute(SESSION_HISTORY_KEY) instanceof List<?> lista)) {
                cronologia = new ArrayList<>();
                session.setAttribute(SESSION_USER_KEY, utenteCorrente);
            } else {
                cronologia = new ArrayList<>();
                for (Object messaggio : lista) {
                    if (messaggio instanceof MessaggioChatbot messaggioChatbot) {
                        cronologia.add(messaggioChatbot);
                    }
                }
            }
            cronologia.add(messaggioUtente);
            cronologia.add(messaggioAssistente);
            while (cronologia.size() > MAX_HISTORY_MESSAGES) {
                cronologia.removeFirst();
            }
            session.setAttribute(SESSION_HISTORY_KEY, cronologia);
        }
    }

    private static String risolviNomeNeed(
            final Long idNeed,
            final List<NeedOpzioneChatbot> needs) {
        if (idNeed == null || needs == null) {
            return null;
        }
        return needs.stream()
                .filter(need -> need.idNeed() == idNeed)
                .map(NeedOpzioneChatbot::nome)
                .findFirst()
                .orElse(null);
    }

    private static String normalizzaDomanda(final String domanda) {
        return domanda == null ? "" : domanda.trim();
    }

    private List<MessaggioChatbot> recuperaCronologiaPerModello(
            final HttpSession session,
            final Authentication authentication) {
        final List<MessaggioChatbot> cronologia = recuperaCronologia(session, authentication)
                .stream()
                .filter(messaggio -> !messaggio.diRiserva())
                .filter(messaggio -> messaggio.testo() != null
                        && !messaggio.testo().isBlank())
                .filter(messaggio -> ROLE_USER.equals(messaggio.ruolo())
                        || ROLE_ASSISTANT.equals(messaggio.ruolo()))
                .toList();
        return cronologia.subList(Math.max(0, cronologia.size() - 6), cronologia.size());
    }

    private static String nomeUtente(final Authentication authentication) {
        return authentication == null ? null : authentication.getName();
    }

    private static String emailVolontario(final Authentication authentication) {
        return authentication == null ? null : authentication.getName();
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
