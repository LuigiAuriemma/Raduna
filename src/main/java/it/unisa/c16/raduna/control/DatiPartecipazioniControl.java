package it.unisa.c16.raduna.control;

import it.unisa.c16.raduna.model.DettaglioNeed;

public interface DatiPartecipazioniControl {

    DettaglioNeed verificaCandidatura(long idNeed, String emailVolontario);

    void registraCandidatura(long idNeed, String emailVolontario);

    void registraCheckIn(long idCandidatura, String emailVolontario);

    void registraCheckOut(long idCandidatura, String emailVolontario);
}
