package it.unisa.c16.raduna.service;

import it.unisa.c16.raduna.model.Candidatura;
import java.util.List;

public class ChiusuraNeedException extends RuntimeException {

    private final List<String> volontariSenzaCheckout;
    private final List<Candidatura> candidatureSenzaCheckout;

    public ChiusuraNeedException(final String message) {
        this(message, List.of(), List.of());
    }

    public ChiusuraNeedException(
            final String message,
            final List<String> volontariSenzaCheckout) {
        this(message, volontariSenzaCheckout, List.of());
    }

    public ChiusuraNeedException(
            final String message,
            final List<String> volontariSenzaCheckout,
            final List<Candidatura> candidatureSenzaCheckout) {
        super(message);
        this.volontariSenzaCheckout = List.copyOf(volontariSenzaCheckout);
        this.candidatureSenzaCheckout = List.copyOf(candidatureSenzaCheckout);
    }

    public List<String> getVolontariSenzaCheckout() {
        return volontariSenzaCheckout;
    }

    public List<Candidatura> getCandidatureSenzaCheckout() {
        return candidatureSenzaCheckout;
    }
}
