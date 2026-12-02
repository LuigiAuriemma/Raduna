package it.unisa.c16.raduna.model;

public record NeedPubblicato(
        long idNeed,
        String nome,
        String nomeEmergenza,
        String indirizzoIntervento,
        String gravita,
        int numeroVolontariRichiesti,
        int numeroVolontariAssegnati,
        String stato) {
}
