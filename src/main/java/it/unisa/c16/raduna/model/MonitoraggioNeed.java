package it.unisa.c16.raduna.model;

public record MonitoraggioNeed(
        long idNeed,
        String nome,
        int numeroVolontariRichiesti,
        int numeroVolontariAssegnati,
        int numeroVolontariPresenti,
        String stato) {
}
