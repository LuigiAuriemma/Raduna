package it.unisa.c16.raduna.model;

import java.time.LocalDate;
import java.util.List;

public record EmergenzaGestita(
        long idEmergenza,
        String nome,
        String areaGeografica,
        LocalDate dataInizio,
        LocalDate dataChiusura,
        String nomeCategoria,
        String stato,
        List<NeedPubblicato> needs) {

    public EmergenzaGestita {
        needs = needs == null ? List.of() : List.copyOf(needs);
    }
}
