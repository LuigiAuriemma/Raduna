package it.unisa.c16.raduna.model;

import java.util.List;

public record DettaglioNeed(
        long idNeed,
        String nome,
        String nomeEmergenza,
        String categoriaEmergenza,
        String indirizzoIntervento,
        String descrizione,
        String gravita,
        List<String> competenzeRichieste,
        List<String> mezziRichiesti,
        int numeroVolontariRichiesti,
        int numeroVolontariAssegnati,
        String stato) {

    public DettaglioNeed {
        competenzeRichieste = List.copyOf(competenzeRichieste);
        mezziRichiesti = List.copyOf(mezziRichiesti);
    }
}
