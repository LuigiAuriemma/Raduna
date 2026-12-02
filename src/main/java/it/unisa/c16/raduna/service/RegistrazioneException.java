package it.unisa.c16.raduna.service;

public class RegistrazioneException extends RuntimeException {

    private final String campo;

    public RegistrazioneException(String campo, String message) {
        super(message);
        this.campo = campo;
    }

    public String getCampo() {
        return campo;
    }
}
