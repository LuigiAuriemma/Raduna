package it.unisa.c16.raduna.control;

public class ChatbotForm {

    private String domanda = "";
    private Long idNeed;

    public String getDomanda() {
        return domanda;
    }

    public void setDomanda(final String domanda) {
        this.domanda = domanda;
    }

    public Long getIdNeed() {
        return idNeed;
    }

    public void setIdNeed(final Long idNeed) {
        this.idNeed = idNeed;
    }
}
