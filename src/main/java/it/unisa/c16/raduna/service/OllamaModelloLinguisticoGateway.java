package it.unisa.c16.raduna.service;

import it.unisa.c16.raduna.model.MessaggioChatbot;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.List;
import java.util.Locale;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import tools.jackson.core.JacksonException;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;
import tools.jackson.databind.node.ArrayNode;
import tools.jackson.databind.node.ObjectNode;

@Component
public class OllamaModelloLinguisticoGateway implements ModelloLinguisticoGateway {

    private static final String LOCALHOST = "localhost";
    private static final String IPV4_LOOPBACK = "127.0.0.1";
    private static final String IPV6_LOOPBACK = "::1";
    private static final int NUM_PREDICT = 180;
    private static final double TEMPERATURE = 0.2;

    private final ObjectMapper objectMapper;
    private final HttpClient httpClient;
    private final URI endpoint;
    private final String model;
    private final Duration timeout;

    public OllamaModelloLinguisticoGateway(
            final ObjectMapper objectMapper,
            @Value("${raduna.ai.url}") final String aiUrl,
            @Value("${raduna.ai.model}") final String model,
            @Value("${raduna.ai.timeout-ms}") final long timeoutMs) {
        if (model == null || model.isBlank()) {
            throw new IllegalArgumentException("Il modello AI deve essere configurato.");
        }
        if (timeoutMs <= 0) {
            throw new IllegalArgumentException("Il timeout AI deve essere positivo.");
        }
        this.objectMapper = objectMapper;
        this.endpoint = validaEndpoint(aiUrl);
        this.model = model;
        this.timeout = Duration.ofMillis(timeoutMs);
        this.httpClient = HttpClient.newBuilder()
                .connectTimeout(timeout)
                .build();
    }

    @Override
    public String generaRisposta(final String promptSistema, final String domanda) {
        return generaRisposta(promptSistema, List.of(), domanda);
    }

    @Override
    public String generaRisposta(
            final String promptSistema,
            final List<MessaggioChatbot> cronologia,
            final String domanda) {
        final String body = creaBody(promptSistema, cronologia, domanda);
        final HttpRequest request = HttpRequest.newBuilder(endpoint)
                .timeout(timeout)
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(body))
                .build();
        final HttpResponse<String> response;
        try {
            response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
        } catch (InterruptedException exception) {
            Thread.currentThread().interrupt();
            throw new ModelloLinguisticoException(
                    "La richiesta al modello è stata interrotta.", exception);
        } catch (IOException exception) {
            throw new ModelloLinguisticoException(
                    "Il modello locale non è al momento raggiungibile.", exception);
        }
        if (response.statusCode() < 200 || response.statusCode() >= 300) {
            throw new ModelloLinguisticoException(
                    "Il modello locale ha restituito una risposta non valida.");
        }
        return estraiRisposta(response.body());
    }

    private String creaBody(
            final String promptSistema,
            final List<MessaggioChatbot> cronologia,
            final String domanda) {
        final ObjectNode json = objectMapper.createObjectNode();
        json.put("model", model);
        final ArrayNode messages = json.putArray("messages");
        aggiungiMessaggio(messages, "system", promptSistema);
        for (MessaggioChatbot messaggio : cronologia) {
            if (messaggio == null || messaggio.diRiserva() || messaggio.testo() == null) {
                continue;
            }
            final String role = switch (
                    messaggio.ruolo() == null ? "" : messaggio.ruolo()) {
                case "utente" -> "user";
                case "assistente" -> "assistant";
                default -> null;
            };
            if (role != null && !messaggio.testo().isBlank()) {
                aggiungiMessaggio(messages, role, messaggio.testo());
            }
        }
        aggiungiMessaggio(messages, "user", domanda);
        json.put("stream", false);
        final ObjectNode options = json.putObject("options");
        options.put("num_predict", NUM_PREDICT);
        options.put("temperature", TEMPERATURE);
        try {
            return objectMapper.writeValueAsString(json);
        } catch (JacksonException exception) {
            throw new ModelloLinguisticoException(
                    "Non è stato possibile preparare la richiesta al modello.", exception);
        }
    }

    private static void aggiungiMessaggio(
            final ArrayNode messages,
            final String role,
            final String content) {
        final ObjectNode message = messages.addObject();
        message.put("role", role);
        message.put("content", content);
    }

    private String estraiRisposta(final String body) {
        try {
            final JsonNode json = objectMapper.readTree(body);
            final JsonNode message = json == null ? null : json.get("message");
            final JsonNode answer = message == null || !message.isObject()
                    ? null
                    : message.get("content");
            if (answer == null || !answer.isTextual()) {
                throw new ModelloLinguisticoException(
                        "Il modello locale ha restituito una risposta non valida.");
            }
            return answer.textValue();
        } catch (JacksonException exception) {
            throw new ModelloLinguisticoException(
                    "Il modello locale ha restituito una risposta non valida.", exception);
        }
    }

    private static URI validaEndpoint(final String aiUrl) {
        final URI uri;
        try {
            uri = URI.create(aiUrl);
        } catch (IllegalArgumentException exception) {
            throw new IllegalArgumentException(
                    "L'URL del modello AI non è valido.", exception);
        }
        final String scheme = uri.getScheme();
        final String host = normalizzaHost(uri.getHost());
        if (!uri.isAbsolute()
                || scheme == null
                || !(scheme.equalsIgnoreCase("http") || scheme.equalsIgnoreCase("https"))
                || uri.getRawUserInfo() != null
                || !isLoopbackHost(host)) {
            throw new IllegalArgumentException(
                    "Il modello AI deve usare un URL HTTP(S) locale di loopback.");
        }
        return uri;
    }

    private static String normalizzaHost(final String host) {
        if (host == null) {
            return "";
        }
        if (host.startsWith("[") && host.endsWith("]")) {
            return host.substring(1, host.length() - 1).toLowerCase(Locale.ROOT);
        }
        return host.toLowerCase(Locale.ROOT);
    }

    private static boolean isLoopbackHost(final String host) {
        return LOCALHOST.equals(host)
                || IPV4_LOOPBACK.equals(host)
                || IPV6_LOOPBACK.equals(host);
    }
}
