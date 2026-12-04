package it.unisa.c16.raduna.service;

import it.unisa.c16.raduna.model.Candidatura;
import it.unisa.c16.raduna.storage.CandidaturaDAO;
import it.unisa.c16.raduna.storage.NeedDao;
import java.util.Locale;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CheckInNeedService {

    private static final String STATO_ACCETTATA = "ACCETTATA";
    private static final String STATO_PRESENTE = "PRESENTE SUL LUOGO";
    private static final String ERRORE_PARTECIPAZIONE_NON_DISPONIBILE =
            "La partecipazione non è disponibile per il check-in.";
    private static final String ERRORE_NON_ACCETTATA =
            "Puoi effettuare il check-in solo dopo l'accettazione della candidatura.";
    private static final String ERRORE_NEED_CHIUSO =
            "Il Need non è attivo: non è possibile effettuare il check-in.";
    private static final String ERRORE_CHECK_IN_GIA_REGISTRATO =
            "Il check-in per questa partecipazione è già stato registrato.";

    private final CandidaturaDAO candidaturaDAO;
    private final NeedDao needDao;

    public CheckInNeedService(
            final CandidaturaDAO candidaturaDAO,
            final NeedDao needDao) {
        this.candidaturaDAO = candidaturaDAO;
        this.needDao = needDao;
    }

    @Transactional
    public void registraCheckIn(
            final long idCandidatura,
            final String emailVolontario) {
        if (idCandidatura <= 0 || emailVolontario == null || emailVolontario.isBlank()) {
            throw new CheckInNeedException(ERRORE_PARTECIPAZIONE_NON_DISPONIBILE);
        }

        final String email = emailVolontario.trim();
        final Candidatura candidaturaIniziale = candidaturaDAO
                .findByIdAndVolunteerEmail(idCandidatura, email)
                .orElseThrow(() -> new CheckInNeedException(
                        ERRORE_PARTECIPAZIONE_NON_DISPONIBILE));

        final String statoNeed = needDao.findStateByIdForUpdate(candidaturaIniziale.idNeed())
                .orElseThrow(() -> new CheckInNeedException(ERRORE_NEED_CHIUSO));
        if (!needAttivo(statoNeed)) {
            throw new CheckInNeedException(ERRORE_NEED_CHIUSO);
        }

        final Candidatura candidatura = candidaturaDAO
                .findByIdAndVolunteerEmailForUpdate(idCandidatura, email)
                .orElseThrow(() -> new CheckInNeedException(
                        ERRORE_PARTECIPAZIONE_NON_DISPONIBILE));
        validaStatoCandidatura(candidatura);

        if (candidaturaDAO.registraCheckIn(idCandidatura, email) != 1) {
            throw new CheckInNeedException(
                    ERRORE_PARTECIPAZIONE_NON_DISPONIBILE);
        }
    }

    private void validaStatoCandidatura(final Candidatura candidatura) {
        final String stato = normalizza(candidatura.stato());
        if (STATO_PRESENTE.equals(stato) || candidatura.dataOraCheckIn() != null) {
            throw new CheckInNeedException(ERRORE_CHECK_IN_GIA_REGISTRATO);
        }
        if (!STATO_ACCETTATA.equals(stato)) {
            throw new CheckInNeedException(ERRORE_NON_ACCETTATA);
        }
        if (candidatura.dataOraCheckOut() != null) {
            throw new CheckInNeedException(ERRORE_PARTECIPAZIONE_NON_DISPONIBILE);
        }
    }

    private boolean needAttivo(final String stato) {
        final String statoNormalizzato = normalizza(stato);
        return "APERTO".equals(statoNormalizzato)
                || "COPERTO".equals(statoNormalizzato);
    }

    private String normalizza(final String stato) {
        return stato == null ? "" : stato.trim().toUpperCase(Locale.ROOT);
    }
}
