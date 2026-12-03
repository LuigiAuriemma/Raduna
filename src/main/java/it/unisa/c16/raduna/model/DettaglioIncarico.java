package it.unisa.c16.raduna.model;

import java.util.List;

public record DettaglioIncarico(
        long idCandidatura,
        long idNeed,
        String nomeNeed,
        String descrizione,
        String gravita,
        String indirizzoIntervento,
        String cap,
        String localita,
        List<String> mezziRichiesti) {

    public DettaglioIncarico {
        mezziRichiesti = mezziRichiesti == null ? List.of() : List.copyOf(mezziRichiesti);
    }
}
