package it.unisa.c16.raduna.model;

import java.time.LocalDateTime;

public record Candidatura(
        Long idCandidatura,
        String stato,
        LocalDateTime dataOraCheckIn,
        LocalDateTime dataOraCheckOut,
        int puntiOttenuti,
        String emailVolontario,
        String tipoVolontario,
        Long idNeed) {
}
