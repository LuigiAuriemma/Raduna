package it.unisa.c16.raduna.service;

public class AssegnazioneVolontariException extends RuntimeException {

    private final boolean notFound;

    public AssegnazioneVolontariException(final String message) {
        this(message, false);
    }

    public AssegnazioneVolontariException(
            final String message,
            final boolean notFound) {
        super(message);
        this.notFound = notFound;
    }

    public boolean isNotFound() {
        return notFound;
    }
}
