package it.unisa.c16.raduna.model;

public record NeedAperto(
        long idNeed,
        String nome,
        String descrizione,
        String indirizzoIntervento,
        String cap,
        String localita,
        String gravita,
        int numeroVolontariRichiesti,
        int numeroVolontariAssegnati,
        String stato) {
}
