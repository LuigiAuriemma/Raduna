package it.unisa.c16.raduna.service;

public class ModelloLinguisticoException extends RuntimeException {

    public ModelloLinguisticoException(final String message) {
        super(message);
    }

    public ModelloLinguisticoException(final String message, final Throwable cause) {
        super(message, cause);
    }
}
