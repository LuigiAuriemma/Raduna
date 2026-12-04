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

    public boolean checkInDisponibile() {
        return "ACCETTATA".equalsIgnoreCase(stato)
                && dataOraCheckIn == null
                && dataOraCheckOut == null
                && ("aperto".equalsIgnoreCase(need.stato())
                || "coperto".equalsIgnoreCase(need.stato()));
    }

    public boolean checkOutDisponibile() {
        return "PRESENTE SUL LUOGO".equalsIgnoreCase(stato)
                && dataOraCheckIn != null
                && dataOraCheckOut == null
                && ("aperto".equalsIgnoreCase(need.stato())
                || "coperto".equalsIgnoreCase(need.stato()));
    }
}
