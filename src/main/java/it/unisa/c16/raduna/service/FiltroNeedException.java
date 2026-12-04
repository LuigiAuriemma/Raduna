package it.unisa.c16.raduna.service;

import java.util.Set;

public class FiltroNeedException extends RuntimeException {

    private final Set<String> campiErrore;

    public FiltroNeedException(
            final String message,
            final Set<String> campiErrore) {
        super(message);
        this.campiErrore = Set.copyOf(campiErrore);
    }

    public Set<String> campiErrore() {
        return campiErrore;
    }
}
