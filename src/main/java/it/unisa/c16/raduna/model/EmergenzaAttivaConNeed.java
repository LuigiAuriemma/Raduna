package it.unisa.c16.raduna.model;

import java.time.LocalDate;
import java.util.List;

public record EmergenzaAttivaConNeed(
        long idEmergenza,
        String nome,
        String areaGeografica,
        LocalDate dataInizio,
        String nomeCategoria,
        String stato,
        List<NeedAperto> needAperti) {

    public EmergenzaAttivaConNeed {
        needAperti = needAperti == null ? List.of() : List.copyOf(needAperti);
    }
}
