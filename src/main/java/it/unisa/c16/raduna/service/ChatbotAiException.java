package it.unisa.c16.raduna.service;

public class ChatbotAiException extends RuntimeException {

    private final String campo;

    public ChatbotAiException(final String message, final String campo) {
        super(message);
        this.campo = campo;
    }

    public String getCampo() {
        return campo;
    }
}
