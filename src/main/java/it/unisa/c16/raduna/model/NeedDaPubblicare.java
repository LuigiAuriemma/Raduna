package it.unisa.c16.raduna.model;

import java.util.List;

public record NeedDaPubblicare(
        long idEmergenza,
        String nomeEmergenza,
        String nome,
        String indirizzoIntervento,
        String cap,
        String descrizione,
        String gravita,
        List<String> competenzeRichieste,
        List<String> mezziRichiesti,
        int numeroVolontariRichiesti) {
}
