package it.unisa.c16.raduna.model;

import java.util.List;

public record RiepilogoEmergenza(
        DatiEmergenza emergenza,
        int numeroNeedCompletati,
        int numeroNeedTotali,
        int numeroVolontariImpiegati,
        List<NeedValutazione> needs) {

    public RiepilogoEmergenza {
        needs = needs == null ? List.of() : List.copyOf(needs);
    }
}
