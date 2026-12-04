package it.unisa.c16.raduna.model;

public record CoperturaNeed(
        long idNeed,
        int numeroVolontariAssegnati,
        int numeroVolontariRichiesti,
        String stato) {
}
