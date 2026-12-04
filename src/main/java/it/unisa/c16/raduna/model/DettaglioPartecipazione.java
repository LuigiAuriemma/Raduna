package it.unisa.c16.raduna.model;

import java.time.LocalDateTime;

public record DettaglioPartecipazione(
        long idCandidatura,
        DettaglioNeed need,
        String stato,
        LocalDateTime dataOraCheckIn,
        LocalDateTime dataOraCheckOut,
        int puntiOttenuti,
        boolean annullabile) {
}
