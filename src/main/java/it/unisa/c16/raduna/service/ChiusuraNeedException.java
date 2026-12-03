package it.unisa.c16.raduna.service;

import java.util.List;

public class ChiusuraNeedException extends RuntimeException {

    private final List<String> volontariSenzaCheckout;

    public ChiusuraNeedException(final String message) {
        this(message, List.of());
    }

    public ChiusuraNeedException(
            final String message,
            final List<String> volontariSenzaCheckout) {
        super(message);
        this.volontariSenzaCheckout = List.copyOf(volontariSenzaCheckout);
    }

    public List<String> getVolontariSenzaCheckout() {
        return volontariSenzaCheckout;
    }
}
