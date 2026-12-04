package it.unisa.c16.raduna.model;

import java.time.LocalDate;

public record DatiEmergenza(
        long idEmergenza,
        String nome,
        String areaGeografica,
        LocalDate dataInizio,
        LocalDate dataChiusura,
        String nomeCategoria,
        String stato) {
}
