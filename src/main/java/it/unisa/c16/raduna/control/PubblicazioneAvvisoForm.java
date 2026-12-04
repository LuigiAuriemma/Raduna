package it.unisa.c16.raduna.control;

public class PubblicazioneAvvisoForm {

    private String idEmergenza = "";
    private String titolo = "";
    private String testo = "";

    public String getIdEmergenza() {
        return idEmergenza;
    }

    public void setIdEmergenza(final String idEmergenza) {
        this.idEmergenza = idEmergenza;
    }

    public String getTitolo() {
        return titolo;
    }

    public void setTitolo(final String titolo) {
        this.titolo = titolo;
    }

    public String getTesto() {
        return testo;
    }

    public void setTesto(final String testo) {
        this.testo = testo;
    }
}
