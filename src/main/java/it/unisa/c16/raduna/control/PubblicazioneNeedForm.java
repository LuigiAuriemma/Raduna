package it.unisa.c16.raduna.control;

import java.util.ArrayList;
import java.util.List;

public class PubblicazioneNeedForm {

    private Long idEmergenza;
    private String nome = "";
    private String indirizzoIntervento = "";
    private String descrizione = "";
    private String gravita = "";
    private List<String> competenzeRichieste = new ArrayList<>();
    private List<String> mezziRichiesti = new ArrayList<>();
    private String numeroVolontariRichiesti = "";

    public Long getIdEmergenza() {
        return idEmergenza;
    }

    public void setIdEmergenza(final Long idEmergenza) {
        this.idEmergenza = idEmergenza;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(final String nome) {
        this.nome = nome;
    }

    public String getIndirizzoIntervento() {
        return indirizzoIntervento;
    }

    public void setIndirizzoIntervento(final String indirizzoIntervento) {
        this.indirizzoIntervento = indirizzoIntervento;
    }

    public String getDescrizione() {
        return descrizione;
    }

    public void setDescrizione(final String descrizione) {
        this.descrizione = descrizione;
    }

    public String getGravita() {
        return gravita;
    }

    public void setGravita(final String gravita) {
        this.gravita = gravita;
    }

    public List<String> getCompetenzeRichieste() {
        return competenzeRichieste;
    }

    public void setCompetenzeRichieste(final List<String> competenzeRichieste) {
        this.competenzeRichieste = competenzeRichieste == null
                ? new ArrayList<>()
                : new ArrayList<>(competenzeRichieste);
    }

    public List<String> getMezziRichiesti() {
        return mezziRichiesti;
    }

    public void setMezziRichiesti(final List<String> mezziRichiesti) {
        this.mezziRichiesti = mezziRichiesti == null
                ? new ArrayList<>()
                : new ArrayList<>(mezziRichiesti);
    }

    public String getNumeroVolontariRichiesti() {
        return numeroVolontariRichiesti;
    }

    public void setNumeroVolontariRichiesti(final String numeroVolontariRichiesti) {
        this.numeroVolontariRichiesti = numeroVolontariRichiesti;
    }
}
