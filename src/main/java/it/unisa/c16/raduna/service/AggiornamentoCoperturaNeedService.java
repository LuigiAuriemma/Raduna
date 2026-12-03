package it.unisa.c16.raduna.service;

import it.unisa.c16.raduna.model.CoperturaNeed;
import it.unisa.c16.raduna.storage.NeedDao;
import it.unisa.c16.raduna.storage.UtenteDao;
import java.util.List;
import java.util.Optional;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AggiornamentoCoperturaNeedService {

    private final NeedDao needDao;
    private final UtenteDao utenteDao;

    public AggiornamentoCoperturaNeedService(
            final NeedDao needDao,
            final UtenteDao utenteDao) {
        this.needDao = needDao;
        this.utenteDao = utenteDao;
    }

    /**
     * Hook esposto tramite DatiNeedControl: chiamare una sola volta dopo
     * la transizione riuscita della candidatura a "Accettata", nella stessa
     * transazione.
     */
    @Transactional
    public void registraApprovazioneCandidatura(final long idNeed) {
        if (needDao.incrementAssignedVolunteers(idNeed) != 1) {
            throw new IllegalStateException(
                    "La candidatura non può essere approvata: il Need non è più aperto "
                            + "o ha già raggiunto il numero di volontari richiesto.");
        }
    }

    /**
     * Hook esposto tramite DatiNeedControl: chiamare una sola volta dopo
     * l'annullamento riuscito di una partecipazione già assegnata, nella
     * transazione che aggiorna la candidatura.
     */
    @Transactional
    public void registraAnnullamentoAssegnazione(final long idNeed) {
        if (needDao.decrementAssignedVolunteers(idNeed) != 1) {
            throw new IllegalStateException(
                    "La copertura del Need non può essere aggiornata: "
                            + "non risultano volontari assegnati da rimuovere.");
        }
    }

    @Transactional(readOnly = true)
    public Optional<CoperturaNeed> visualizzaCopertura(final long idNeed) {
        return needDao.findCoverageByNeedId(idNeed);
    }

    @Transactional(readOnly = true)
    public List<CoperturaNeed> visualizzaCoperturaPerAmministratore(
            final String emailAmministratore) {
        if (emailAmministratore == null || emailAmministratore.isBlank()
                || !utenteDao.existsPublicAdministratorByEmail(emailAmministratore)) {
            throw new AccessDeniedException(
                    "Solo un pubblico amministratore può visualizzare la copertura dei Need.");
        }

        return List.copyOf(needDao.findCoverageByAdminEmail(emailAmministratore));
    }
}
