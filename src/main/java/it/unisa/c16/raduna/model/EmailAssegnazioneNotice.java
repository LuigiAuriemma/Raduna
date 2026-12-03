package it.unisa.c16.raduna.model;

import java.util.List;

public record EmailAssegnazioneNotice(
        long idCandidatura,
        long idNeed,
        String emailVolontario,
        String nomeVolontario,
        String nomeNeed,
        String indirizzoIntervento,
        String cap,
        String localita,
        List<String> mezziRichiesti) {

    public EmailAssegnazioneNotice {
        mezziRichiesti = mezziRichiesti == null ? List.of() : List.copyOf(mezziRichiesti);
    }
}
