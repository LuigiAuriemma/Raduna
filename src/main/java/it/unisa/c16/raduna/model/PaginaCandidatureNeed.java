package it.unisa.c16.raduna.model;

import java.util.List;

public record PaginaCandidatureNeed(
        NeedDaModificare need,
        List<CandidaturaInValutazione> candidature) {

    public PaginaCandidatureNeed {
        candidature = List.copyOf(candidature);
    }
}
