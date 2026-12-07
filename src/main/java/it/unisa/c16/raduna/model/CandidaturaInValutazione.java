package it.unisa.c16.raduna.model;

import java.util.List;

public record CandidaturaInValutazione(
        long idCandidatura,
        String nome,
        String cognome,
        List<String> competenze,
        List<String> mezzi,
        Double distanzaKm,
        int numeroCompetenzeRichiestePossedute,
        List<String> competenzeRichiestePossedute) {

    public CandidaturaInValutazione {
        competenze = List.copyOf(competenze);
        mezzi = List.copyOf(mezzi);
        competenzeRichiestePossedute = List.copyOf(competenzeRichiestePossedute);
    }

    public boolean competenzaRichiestaPosseduta(final String competenza) {
        return competenza != null
                && competenzeRichiestePossedute.stream()
                        .anyMatch(valore -> valore.equalsIgnoreCase(competenza));
    }
}
