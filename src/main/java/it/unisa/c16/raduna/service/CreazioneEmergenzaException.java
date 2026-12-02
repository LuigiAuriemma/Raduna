package it.unisa.c16.raduna.service;

public class CreazioneEmergenzaException extends RuntimeException {

    private final String campo;

    public CreazioneEmergenzaException(String campo, String message) {
        super(message);
        this.campo = campo;
    }

    public String getCampo() {
        return campo;
    }
}
