package it.unisa.c16.raduna.service;

import it.unisa.c16.raduna.model.Candidatura;
import it.unisa.c16.raduna.storage.CandidaturaDAO;
import java.util.List;
import java.util.Set;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class VerificaCheckOutNeedService implements VerificaCheckOutNeed {

    private static final Set<String> STATI_NON_ASSEGNATI = Set.of(
            "In attesa di valutazione",
            "Rifiutata",
            "Annullata");

    private final CandidaturaDAO candidaturaDAO;

    public VerificaCheckOutNeedService(final CandidaturaDAO candidaturaDAO) {
        this.candidaturaDAO = candidaturaDAO;
    }

    @Override
    @Transactional
    public EsitoVerificaCheckOutNeed verificaCheckOutNeed(final long idNeed) {
        final List<Candidatura> candidature = candidaturaDAO.findByNeedForClosure(idNeed);
        final List<Candidatura> partecipanti = candidature.stream()
                .filter(this::candidaturaAssegnata)
                .filter(candidatura -> candidatura.dataOraCheckIn() != null)
                .toList();
        final List<Candidatura> candidatureSenzaCheckout = partecipanti.stream()
                .filter(candidatura -> candidatura.dataOraCheckOut() == null)
                .toList();
        final List<String> volontariSenzaCheckout = candidatureSenzaCheckout.stream()
                .map(candidatura -> candidatura.emailVolontario() == null
                        ? "Candidatura " + candidatura.idCandidatura()
                        : candidatura.emailVolontario())
                .toList();

        return new EsitoVerificaCheckOutNeed(
                candidature,
                volontariSenzaCheckout,
                volontariSenzaCheckout.isEmpty(),
                candidatureSenzaCheckout);
    }

    private boolean candidaturaAssegnata(final Candidatura candidatura) {
        return !STATI_NON_ASSEGNATI.contains(candidatura.stato());
    }
}
