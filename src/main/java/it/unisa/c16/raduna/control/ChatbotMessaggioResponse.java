package it.unisa.c16.raduna.control;

import it.unisa.c16.raduna.model.MessaggioChatbot;
import it.unisa.c16.raduna.model.NeedOpzioneChatbot;
import java.util.List;

public record ChatbotMessaggioResponse(
        MessaggioChatbot messaggioUtente,
        MessaggioChatbot messaggioAssistente,
        String errore,
        String campoErrore,
        List<NeedOpzioneChatbot> needs) {

    public static ChatbotMessaggioResponse ok(
            final MessaggioChatbot messaggioUtente,
            final MessaggioChatbot messaggioAssistente) {
        return new ChatbotMessaggioResponse(
                messaggioUtente, messaggioAssistente, null, null, null);
    }

    public static ChatbotMessaggioResponse errore(
            final String errore,
            final String campoErrore,
            final List<NeedOpzioneChatbot> needs) {
        return new ChatbotMessaggioResponse(
                null,
                null,
                errore,
                campoErrore,
                needs == null ? null : List.copyOf(needs));
    }
}
