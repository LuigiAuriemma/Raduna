package it.unisa.c16.raduna.model;

import java.util.List;

public record DatiNeedValidi(
        String nome,
        String indirizzoIntervento,
        String cap,
        String descrizione,
        String gravita,
        List<String> competenzeRichieste,
        List<String> mezziRichiesti,
        int numeroVolontariRichiesti) {

    public DatiNeedValidi {
        competenzeRichieste = List.copyOf(competenzeRichieste);
        mezziRichiesti = List.copyOf(mezziRichiesti);
    }
}
