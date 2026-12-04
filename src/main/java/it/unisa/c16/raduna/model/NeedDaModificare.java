package it.unisa.c16.raduna.model;

import java.util.List;

public record NeedDaModificare(
        long idNeed,
        String nomeEmergenza,
        String nome,
        String indirizzoIntervento,
        String cap,
        String descrizione,
        String gravita,
        List<String> competenzeRichieste,
        List<String> mezziRichiesti,
        int numeroVolontariRichiesti,
        int numeroVolontariAssegnati,
        String stato) {

    public NeedDaModificare {
        competenzeRichieste = List.copyOf(competenzeRichieste);
        mezziRichiesti = List.copyOf(mezziRichiesti);
    }
}
