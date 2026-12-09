package it.unisa.c16.raduna.service;

import it.unisa.c16.raduna.model.Candidatura;
import it.unisa.c16.raduna.storage.CandidaturaDAO;
import it.unisa.c16.raduna.storage.NeedDao;
import java.util.Locale;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CheckOutNeedService {

    private static final String STATO_PRESENTE = "PRESENTE SUL LUOGO";
    private static final String ERRORE_PARTECIPAZIONE_NON_DISPONIBILE =
            "La partecipazione non è disponibile per il check-out.";
    private static final String ERRORE_CHECK_IN_MANCANTE =
            "Devi effettuare il check-in prima del check-out.";
    private static final String ERRORE_NEED_CHIUSO =
            "Il Need non è attivo: non è possibile effettuare il check-out.";
    private static final String ERRORE_CHECK_OUT_GIA_REGISTRATO =
            "Il check-out per questa partecipazione è già stato registrato.";

    private final CandidaturaDAO candidaturaDAO;
    private final NeedDao needDao;

    public CheckOutNeedService(
            final CandidaturaDAO candidaturaDAO,
            final NeedDao needDao) {
        this.candidaturaDAO = candidaturaDAO;
        this.needDao = needDao;
    }

    @Transactional
    public void registraCheckOut(
            final long idCandidatura,
            final String emailVolontario) {
        if (idCandidatura <= 0 || emailVolontario == null || emailVolontario.isBlank()) {
            throw new CheckOutNeedException(ERRORE_PARTECIPAZIONE_NON_DISPONIBILE);
        }

        final String email = emailVolontario.trim();
        final Candidatura candidaturaIniziale = candidaturaDAO
                .findByIdAndVolunteerEmail(idCandidatura, email)
                .orElseThrow(() -> new CheckOutNeedException(
                        ERRORE_PARTECIPAZIONE_NON_DISPONIBILE));

        final String statoNeed = needDao
                .findStateByIdForUpdate(candidaturaIniziale.idNeed())
                .orElseThrow(() -> new CheckOutNeedException(ERRORE_NEED_CHIUSO));
        if (!needAttivo(statoNeed)) {
            throw new CheckOutNeedException(ERRORE_NEED_CHIUSO);
        }

        final Candidatura candidatura = candidaturaDAO
                .findByIdAndVolunteerEmailForUpdate(idCandidatura, email)
                .orElseThrow(() -> new CheckOutNeedException(
                        ERRORE_PARTECIPAZIONE_NON_DISPONIBILE));
        validaStatoCandidatura(candidatura);

        if (candidaturaDAO.registraCheckOut(idCandidatura, email) != 1) {
            throw new CheckOutNeedException(
                    ERRORE_PARTECIPAZIONE_NON_DISPONIBILE);
        }
    }

    private void validaStatoCandidatura(final Candidatura candidatura) {
        if (candidatura.dataOraCheckOut() != null) {
            throw new CheckOutNeedException(ERRORE_CHECK_OUT_GIA_REGISTRATO);
        }
        if (candidatura.dataOraCheckIn() == null) {
            throw new CheckOutNeedException(ERRORE_CHECK_IN_MANCANTE);
        }
        if (!STATO_PRESENTE.equals(normalizza(candidatura.stato()))) {
            throw new CheckOutNeedException(ERRORE_PARTECIPAZIONE_NON_DISPONIBILE);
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
