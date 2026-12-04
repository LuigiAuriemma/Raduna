package it.unisa.c16.raduna.model;

import java.time.LocalDateTime;

public record PartecipazioneNeed(
        long idCandidatura,
        long idNeed,
        String nomeNeed,
        String categoriaEmergenza,
        String gravitaNeed,
        String indirizzoIntervento,
        String statoNeed,
        String statoPartecipazione,
        LocalDateTime dataOraCheckIn,
        LocalDateTime dataOraCheckOut,
        int puntiOttenuti) {
}
