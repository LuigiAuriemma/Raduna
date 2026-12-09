package it.unisa.c16.raduna.service;

public class CheckOutNeedException extends RuntimeException {

    public CheckOutNeedException(final String message) {
        super(message);
    }
}
