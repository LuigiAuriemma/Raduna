package it.unisa.c16.raduna.service;

import it.unisa.c16.raduna.model.Candidatura;
import java.util.List;

public record EsitoVerificaCheckOutNeed(
        List<Candidatura> candidature,
        List<String> volontariSenzaCheckout,
        boolean tuttiIPartecipantiHannoCheckout,
        List<Candidatura> candidatureSenzaCheckout) {

    public EsitoVerificaCheckOutNeed(
            final List<Candidatura> candidature,
            final List<String> volontariSenzaCheckout,
            final boolean tuttiIPartecipantiHannoCheckout) {
        this(
                candidature,
                volontariSenzaCheckout,
                tuttiIPartecipantiHannoCheckout,
                List.of());
    }

    public EsitoVerificaCheckOutNeed {
        candidature = List.copyOf(candidature);
        volontariSenzaCheckout = List.copyOf(volontariSenzaCheckout);
        candidatureSenzaCheckout = List.copyOf(candidatureSenzaCheckout);
    }
}
