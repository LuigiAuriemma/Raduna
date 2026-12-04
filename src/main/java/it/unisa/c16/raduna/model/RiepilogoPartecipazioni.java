package it.unisa.c16.raduna.model;

import java.util.List;

public record RiepilogoPartecipazioni(
        List<PartecipazioneNeed> inCorso,
        List<PartecipazioneNeed> completate) {

    public RiepilogoPartecipazioni {
        inCorso = List.copyOf(inCorso);
        completate = List.copyOf(completate);
    }
}
