package it.unisa.c16.raduna.service;

/** Segnala un valore di gravità del Need che non consente di assegnare i punti. */
public class GravitaInattesaException extends IllegalArgumentException {

    public GravitaInattesaException(final String message) {
        super(message);
    }
}
