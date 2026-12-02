package it.unisa.c16.raduna.domain;

public record CredenzialiUtente(String email, String passwordHash, String tipoUtente) {

    @Override
    public String toString() {
        return "CredenzialiUtente[email=" + email
                + ", passwordHash=[REDACTED]"
                + ", tipoUtente=" + tipoUtente + "]";
    }
}
