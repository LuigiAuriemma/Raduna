package it.unisa.c16.raduna.control;

public interface DatiPartecipazioniControl {

    void registraCheckIn(long idCandidatura, String emailVolontario);

    void registraCheckOut(long idCandidatura, String emailVolontario);
}
