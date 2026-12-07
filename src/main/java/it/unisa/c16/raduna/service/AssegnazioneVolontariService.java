package it.unisa.c16.raduna.service;

import it.unisa.c16.raduna.control.DatiNeedControl;
import it.unisa.c16.raduna.model.Candidatura;
import it.unisa.c16.raduna.model.CandidaturaInValutazione;
import it.unisa.c16.raduna.model.NeedDaModificare;
import it.unisa.c16.raduna.model.PaginaCandidatureNeed;
import it.unisa.c16.raduna.storage.CandidaturaDAO;
import it.unisa.c16.raduna.storage.NeedDao;
import it.unisa.c16.raduna.storage.UtenteDao;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AssegnazioneVolontariService {

    private final VisualizzazioneCandidatureService visualizzazioneService;
    private final NeedDao needDao;
    private final CandidaturaDAO candidaturaDAO;
    private final UtenteDao utenteDao;
    private final DatiNeedControl datiNeedControl;
    private final NotificaAssegnazioneService notificaService;

    public AssegnazioneVolontariService(
            final VisualizzazioneCandidatureService visualizzazioneService,
            final NeedDao needDao,
            final CandidaturaDAO candidaturaDAO,
            final UtenteDao utenteDao,
            final DatiNeedControl datiNeedControl,
            final NotificaAssegnazioneService notificaService) {
        this.visualizzazioneService = visualizzazioneService;
        this.needDao = needDao;
        this.candidaturaDAO = candidaturaDAO;
        this.utenteDao = utenteDao;
        this.datiNeedControl = datiNeedControl;
        this.notificaService = notificaService;
    }

    @Transactional(readOnly = true)
    public PaginaCandidatureNeed preparaAssegnazione(
            final long idNeed,
            final String emailAmministratore,
            final List<Long> idCandidature) {
        verificaAmministratore(emailAmministratore);
        final Set<Long> selezionate = validaIdCandidature(idCandidature);
        final PaginaCandidatureNeed pagina =
                visualizzazioneService.visualizzaCandidature(
                        idNeed, emailAmministratore)
                        .orElseThrow(() -> new AssegnazioneVolontariException(
                                "Need non trovato.", true));
        verificaNeedAssegnabile(pagina.need());

        final List<CandidaturaInValutazione> riepilogo = new ArrayList<>();
        for (CandidaturaInValutazione candidatura : pagina.candidature()) {
            if (selezionate.contains(candidatura.idCandidatura())) {
                riepilogo.add(candidatura);
            }
        }
        if (riepilogo.size() != selezionate.size()) {
            throw new AssegnazioneVolontariException(
                    "Una o più candidature non sono più valide.");
        }
        verificaPostiLiberi(pagina.need(), riepilogo.size());
        return new PaginaCandidatureNeed(pagina.need(), List.copyOf(riepilogo));
    }

    @Transactional
    public int confermaAssegnazione(
            final long idNeed,
            final String emailAmministratore,
            final List<Long> idCandidature) {
        verificaAmministratore(emailAmministratore);
        final Set<Long> selezionate = validaIdCandidature(idCandidature);
        final NeedDaModificare need =
                needDao.findNeedForModificationForUpdate(
                                idNeed, emailAmministratore)
                        .orElseThrow(() -> new AssegnazioneVolontariException(
                                "Need non trovato.", true));
        verificaNeedAssegnabile(need);
        verificaPostiLiberi(need, selezionate.size());

        final List<Candidatura> candidature =
                candidaturaDAO.findPendingSelectedForUpdate(
                        idNeed, new ArrayList<>(selezionate));
        if (candidature.size() != selezionate.size()) {
            throw new AssegnazioneVolontariException(
                    "Le candidature non sono più valide.");
        }

        for (Candidatura candidatura : candidature) {
            if (!selezionate.contains(candidatura.idCandidatura())) {
                throw new AssegnazioneVolontariException(
                        "Le candidature non sono più valide.");
            }
            final int aggiornate =
                    candidaturaDAO.accettaCandidaturaInAttesa(
                            candidatura.idCandidatura(), idNeed);
            if (aggiornate != 1) {
                throw new AssegnazioneVolontariException(
                        "Le candidature non sono più valide.");
            }
            try {
                datiNeedControl.registraApprovazioneCandidatura(idNeed);
            } catch (IllegalStateException exception) {
                throw new AssegnazioneVolontariException(
                        "I posti disponibili del Need non sono più sufficienti.");
            }
            notificaService.notificaAssegnazione(candidatura.idCandidatura());
        }
        return candidature.size();
    }

    private void verificaAmministratore(final String emailAmministratore) {
        if (emailAmministratore == null
                || emailAmministratore.isBlank()
                || !utenteDao.existsPublicAdministratorByEmail(emailAmministratore)) {
            throw new AccessDeniedException(
                    "Solo un pubblico amministratore può assegnare volontari.");
        }
    }

    private Set<Long> validaIdCandidature(final List<Long> idCandidature) {
        if (idCandidature == null || idCandidature.isEmpty()) {
            throw new AssegnazioneVolontariException(
                    "Seleziona almeno una candidatura.");
        }
        final Set<Long> selezionate = new LinkedHashSet<>();
        for (Long idCandidatura : idCandidature) {
            if (idCandidatura == null || idCandidatura <= 0) {
                throw new AssegnazioneVolontariException(
                        "Selezione delle candidature non valida.");
            }
            if (selezionate.contains(idCandidatura)) {
                throw new AssegnazioneVolontariException(
                        "Le candidature selezionate devono essere distinte.");
            }
            selezionate.add(idCandidatura);
        }
        return selezionate;
    }

    private void verificaNeedAssegnabile(final NeedDaModificare need) {
        if (need.stato() == null
                || !"aperto".equalsIgnoreCase(need.stato().trim())) {
            throw new AssegnazioneVolontariException(
                    "Il Need non è aperto.");
        }
        if (need.numeroVolontariRichiesti() < 0
                || need.numeroVolontariAssegnati() < 0
                || need.numeroVolontariAssegnati()
                        >= need.numeroVolontariRichiesti()) {
            throw new AssegnazioneVolontariException(
                    "Il Need non ha posti liberi.");
        }
    }

    private void verificaPostiLiberi(
            final NeedDaModificare need,
            final int numeroSelezionati) {
        final int postiLiberi = need.numeroVolontariRichiesti()
                - need.numeroVolontariAssegnati();
        if (numeroSelezionati > postiLiberi) {
            throw new AssegnazioneVolontariException(
                    "Il numero di candidature selezionate supera i posti liberi.");
        }
    }
}
