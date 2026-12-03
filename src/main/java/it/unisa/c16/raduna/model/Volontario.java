package it.unisa.c16.raduna.model;

import java.util.List;

public record Volontario(
        String email,
        String nome,
        String cognome,
        String passwordHash,
        String contattoEmergenza,
        String recapitoTelefonico,
        int raggioDisponibilita,
        String posizioneRiferimento,
        List<String> competenze,
        List<String> mezziPosseduti,
        boolean disponibilitaSolleciti,
        boolean visibilitaScoreboard) {

    public Volontario {
        competenze = List.copyOf(competenze);
        mezziPosseduti = List.copyOf(mezziPosseduti);
    }

    @Override
    public String toString() {
        return "Volontario[email=" + email + ", datiProfilo=[REDACTED]]";
    }
}
