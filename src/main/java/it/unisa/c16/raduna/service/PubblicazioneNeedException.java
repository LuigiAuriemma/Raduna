package it.unisa.c16.raduna.service;

public class PubblicazioneNeedException extends RuntimeException {

    private final String campo;

    public PubblicazioneNeedException(final String campo, final String message) {
        super(message);
        this.campo = campo;
    }

    public String getCampo() {
        return campo;
    }
}
