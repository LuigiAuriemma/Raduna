package it.unisa.c16.raduna.service;

public class CandidaturaNeedException extends RuntimeException {

    private final Motivo motivo;

    public CandidaturaNeedException(final Motivo motivo, final String message) {
        super(message);
        this.motivo = motivo;
    }

    public Motivo motivo() {
        return motivo;
    }

    public enum Motivo {
        NEED_INESISTENTE,
        GIA_CANDIDATO,
        NEED_NON_CANDIDABILE
    }
}
