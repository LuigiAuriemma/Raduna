package it.unisa.c16.raduna.control;

import it.unisa.c16.raduna.model.CoperturaNeed;
import java.util.List;
import java.util.Optional;

/**
 * Confine del sottosistema GN: i controlli GPA devono dipendere da questa
 * interfaccia, non direttamente dai service o dai DAO di GN.
 */
public interface DatiNeedControl {

    /**
     * Registra l'approvazione GPA dopo la transizione riuscita della candidatura
     * da "In attesa di valutazione" ad "Accettata". Invocare una sola volta
     * nella stessa transazione e lasciare propagare gli errori affinché anche
     * l'approvazione venga annullata.
     */
    void registraApprovazioneCandidatura(long idNeed);

    /**
     * Registra l'annullamento GPA solo se la partecipazione era già assegnata.
     * Invocare una sola volta dopo la transizione riuscita e nella stessa
     * transazione che aggiorna la candidatura.
     */
    void registraAnnullamentoAssegnazione(long idNeed);

    Optional<CoperturaNeed> visualizzaCopertura(long idNeed);

    List<CoperturaNeed> visualizzaCoperturaPerAmministratore(String emailAmministratore);
}
