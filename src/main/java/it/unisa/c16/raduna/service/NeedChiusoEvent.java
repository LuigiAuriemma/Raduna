package it.unisa.c16.raduna.service;

import java.util.List;

public record NeedChiusoEvent(
        long idNeed,
        String nomeNeed,
        List<String> emailPartecipanti,
        List<String> emailCandidatureRifiutate) {

    public NeedChiusoEvent {
        emailPartecipanti = List.copyOf(emailPartecipanti);
        emailCandidatureRifiutate = List.copyOf(emailCandidatureRifiutate);
    }
}
