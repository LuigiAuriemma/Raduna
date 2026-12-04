package it.unisa.c16.raduna.service;

public class AnnullamentoPartecipazioneException extends IllegalStateException {

    public AnnullamentoPartecipazioneException(final String message) {
        super(message);
    }

    public AnnullamentoPartecipazioneException(
            final String message,
            final Throwable cause) {
        super(message, cause);
    }
}
