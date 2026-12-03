package it.unisa.c16.raduna.service;

import it.unisa.c16.raduna.model.Candidatura;
import java.util.List;

public record EsitoVerificaCheckOutNeed(
        List<Candidatura> candidature,
        List<String> volontariSenzaCheckout,
        boolean tuttiIPartecipantiHannoCheckout) {

    public EsitoVerificaCheckOutNeed {
        candidature = List.copyOf(candidature);
        volontariSenzaCheckout = List.copyOf(volontariSenzaCheckout);
    }
}
