package it.unisa.c16.raduna.service;

import it.unisa.c16.raduna.model.DettaglioNeed;
import it.unisa.c16.raduna.storage.CandidaturaDAO;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CandidaturaNeedService {

    private static final String MESSAGGIO_NEED_INESISTENTE = "Need non trovato.";
    private static final String MESSAGGIO_GIA_CANDIDATO =
            "Hai già inviato una candidatura per questo Need.";
    private static final String MESSAGGIO_NEED_NON_CANDIDABILE =
            "Questo Need non accetta nuove candidature.";

    private final CandidaturaDAO candidaturaDAO;
    private final VisualizzazioneNeedService visualizzazioneNeedService;

    public CandidaturaNeedService(
            final CandidaturaDAO candidaturaDAO,
            final VisualizzazioneNeedService visualizzazioneNeedService) {
        this.candidaturaDAO = candidaturaDAO;
        this.visualizzazioneNeedService = visualizzazioneNeedService;
    }

    @Transactional(readOnly = true)
    public DettaglioNeed verificaCandidatura(
            final long idNeed,
            final String emailVolontario) {
        return controllaCandidatura(idNeed, emailVolontario);
    }

    @Transactional
    public void registraCandidatura(
            final long idNeed,
            final String emailVolontario) {
        controllaCandidatura(idNeed, emailVolontario);

        final int righeInserite;
        try {
            righeInserite = candidaturaDAO.registraCandidaturaSeNeedCandidabile(
                    emailVolontario,
                    idNeed);
        } catch (DuplicateKeyException exception) {
            throw eccezione(
                    CandidaturaNeedException.Motivo.GIA_CANDIDATO,
                    MESSAGGIO_GIA_CANDIDATO);
        }

        if (righeInserite == 0) {
            throw eccezione(
                    CandidaturaNeedException.Motivo.NEED_NON_CANDIDABILE,
                    MESSAGGIO_NEED_NON_CANDIDABILE);
        }
    }

    private DettaglioNeed controllaCandidatura(
            final long idNeed,
            final String emailVolontario) {
        final DettaglioNeed need = visualizzazioneNeedService
                .visualizzaDettagliNeed(idNeed)
                .orElseThrow(() -> eccezione(
                        CandidaturaNeedException.Motivo.NEED_INESISTENTE,
                        MESSAGGIO_NEED_INESISTENTE));

        if (candidaturaDAO.esisteCandidaturaPerVolontarioENeed(
                emailVolontario,
                idNeed)) {
            throw eccezione(
                    CandidaturaNeedException.Motivo.GIA_CANDIDATO,
                    MESSAGGIO_GIA_CANDIDATO);
        }

        if (!"aperto".equalsIgnoreCase(need.stato())
                || need.numeroVolontariAssegnati()
                >= need.numeroVolontariRichiesti()) {
            throw eccezione(
                    CandidaturaNeedException.Motivo.NEED_NON_CANDIDABILE,
                    MESSAGGIO_NEED_NON_CANDIDABILE);
        }

        return need;
    }

    private CandidaturaNeedException eccezione(
            final CandidaturaNeedException.Motivo motivo,
            final String messaggio) {
        return new CandidaturaNeedException(motivo, messaggio);
    }
}
