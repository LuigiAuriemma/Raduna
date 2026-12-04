package it.unisa.c16.raduna.model;

public record NeedConCoordinate(
        long idNeed,
        String nome,
        String categoria,
        int numeroVolontariAssegnati,
        int numeroVolontariRichiesti,
        Coordinate coordinate) {
}
