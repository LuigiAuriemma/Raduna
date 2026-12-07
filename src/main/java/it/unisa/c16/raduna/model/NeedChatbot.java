package it.unisa.c16.raduna.model;

import java.util.List;

public record NeedChatbot(
        long idNeed,
        String nome,
        String descrizione,
        String indirizzoIntervento,
        String cap,
        String gravita,
        String categoria,
        List<String> competenzeRichieste,
        List<String> mezziRichiesti) {

    public NeedChatbot {
        competenzeRichieste = List.copyOf(competenzeRichieste);
        mezziRichiesti = List.copyOf(mezziRichiesti);
    }
}
