package it.unisa.c16.raduna.model;

public record NeedValutazione(
        long idNeed,
        String nome,
        int numeroVolontariRichiesti,
        int numeroVolontariAssegnati,
        int coperturaPercentuale,
        String stato) {
}
