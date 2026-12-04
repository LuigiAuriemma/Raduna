package it.unisa.c16.raduna.model;

public record NeedInLista(
        long idNeed,
        String nome,
        String categoria,
        int numeroVolontariAssegnati,
        int numeroVolontariRichiesti,
        Double distanzaKm) {

    public Long distanzaKmArrotondata() {
        return distanzaKm == null ? null : Math.round(distanzaKm);
    }
}
