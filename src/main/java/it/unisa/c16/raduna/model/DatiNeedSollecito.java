package it.unisa.c16.raduna.model;

public record DatiNeedSollecito(
        long idNeed,
        String nome,
        String indirizzoIntervento,
        String cap,
        int numeroVolontariRichiesti,
        int numeroVolontariAssegnati,
        String stato) {
}
