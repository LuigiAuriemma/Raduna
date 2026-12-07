package it.unisa.c16.raduna.service;

import it.unisa.c16.raduna.model.Need;
import it.unisa.c16.raduna.model.NeedPubblicato;
import it.unisa.c16.raduna.storage.NeedDao;
import it.unisa.c16.raduna.storage.UtenteDao;
import java.util.List;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ChiusuraNeedService {

    private static final String STATO_APERTO = "aperto";
    private static final String STATO_COPERTO = "coperto";

    private final NeedDao needDao;
    private final UtenteDao utenteDao;
    private final VerificaCheckOutNeed verificaCheckOutNeed;
    private final List<NotificaChiusuraNeed> osservatori;

    public ChiusuraNeedService(
            final NeedDao needDao,
            final UtenteDao utenteDao,
            final VerificaCheckOutNeed verificaCheckOutNeed,
            final List<NotificaChiusuraNeed> osservatori) {
        this.needDao = needDao;
        this.utenteDao = utenteDao;
        this.verificaCheckOutNeed = verificaCheckOutNeed;
        this.osservatori = List.copyOf(osservatori);
    }

    @Transactional
    public void chiudiNeed(final long idNeed, final String emailAmministratore) {
        if (emailAmministratore == null || emailAmministratore.isBlank()
                || !utenteDao.existsPublicAdministratorByEmail(emailAmministratore)) {
            throw new AccessDeniedException(
                    "Solo un pubblico amministratore può chiudere un Need.");
        }

        final NeedPubblicato need = needDao.findPublishedForClosure(
                        idNeed,
                        emailAmministratore)
                .orElseThrow(() -> new AccessDeniedException(
                        "Il Need non appartiene all'ente del pubblico amministratore."));
        if (!STATO_APERTO.equals(need.stato()) && !STATO_COPERTO.equals(need.stato())) {
            throw new ChiusuraNeedException("Il Need non è attivo e non può essere chiuso.");
        }

        final EsitoVerificaCheckOutNeed esitoVerifica =
                verificaCheckOutNeed.verificaCheckOutNeed(idNeed);
        if (!esitoVerifica.tuttiIPartecipantiHannoCheckout()) {
            throw new ChiusuraNeedException(
                    "Il Need non può essere chiuso: non tutti i volontari che hanno "
                            + "effettuato il check-in hanno effettuato il check-out.",
                    esitoVerifica.volontariSenzaCheckout(),
                    esitoVerifica.candidatureSenzaCheckout());
        }

        if (needDao.closeNeed(idNeed, emailAmministratore) != 1) {
            throw new ChiusuraNeedException(
                    "Il Need non è stato chiuso perché il suo stato è cambiato.");
        }

        final Need needSubject = new Need(need, esitoVerifica.candidature());
        for (final NotificaChiusuraNeed osservatore : osservatori) {
            needSubject.attach(osservatore);
        }
        needSubject.chiudiNeed();
    }
}
