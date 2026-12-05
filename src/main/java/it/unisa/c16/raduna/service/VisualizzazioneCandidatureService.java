package it.unisa.c16.raduna.service;

import it.unisa.c16.raduna.model.CandidaturaConPosizione;
import it.unisa.c16.raduna.model.CandidaturaInValutazione;
import it.unisa.c16.raduna.model.Coordinate;
import it.unisa.c16.raduna.model.NeedDaModificare;
import it.unisa.c16.raduna.model.PaginaCandidatureNeed;
import it.unisa.c16.raduna.storage.CandidaturaDAO;
import it.unisa.c16.raduna.storage.NeedDao;
import it.unisa.c16.raduna.storage.UtenteDao;
import it.unisa.c16.raduna.storage.ZonaCapDao;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class VisualizzazioneCandidatureService {

    private final UtenteDao utenteDao;
    private final NeedDao needDao;
    private final CandidaturaDAO candidaturaDAO;
    private final ZonaCapDao zonaCapDao;
    private final DistanzaService distanzaService;

    public VisualizzazioneCandidatureService(
            final UtenteDao utenteDao,
            final NeedDao needDao,
            final CandidaturaDAO candidaturaDAO,
            final ZonaCapDao zonaCapDao,
            final DistanzaService distanzaService) {
        this.utenteDao = utenteDao;
        this.needDao = needDao;
        this.candidaturaDAO = candidaturaDAO;
        this.zonaCapDao = zonaCapDao;
        this.distanzaService = distanzaService;
    }

    @Transactional(readOnly = true)
    public Optional<PaginaCandidatureNeed> visualizzaCandidature(
            final long idNeed,
            final String emailAmministratore) {
        verificaAmministratore(emailAmministratore);

        final Optional<NeedDaModificare> needTrovato =
                needDao.findNeedForModification(idNeed, emailAmministratore);
        if (needTrovato.isEmpty()) {
            return Optional.empty();
        }

        final NeedDaModificare need = needTrovato.orElseThrow();
        final Map<Long, List<String>> competenze =
                candidaturaDAO.findCompetenzePosseduteInValutazione(idNeed);
        final Map<Long, List<String>> mezzi =
                candidaturaDAO.findMezziPossedutiInValutazione(idNeed);
        final Optional<Coordinate> coordinateNeed =
                zonaCapDao.findCoordinatesByCap(need.cap());
        final List<CandidaturaInValutazione> candidature = new ArrayList<>();

        for (CandidaturaConPosizione candidatura
                : candidaturaDAO.findCandidatureInValutazione(idNeed)) {
            final List<String> competenzeVolontario =
                    competenze.getOrDefault(candidatura.idCandidatura(), List.of());
            final List<String> mezziVolontario =
                    mezzi.getOrDefault(candidatura.idCandidatura(), List.of());
            final int competenzeRichiestePossedute =
                    contaCompetenzeRichiestePossedute(
                            need.competenzeRichieste(), competenzeVolontario);
            final Double distanzaKm = calcolaDistanza(
                    coordinateNeed, candidatura.posizioneRiferimento());
            final List<String> competenzeRichiestePosseduteElenco =
                    competenzeRichiestePossedute(
                            need.competenzeRichieste(), competenzeVolontario);

            candidature.add(new CandidaturaInValutazione(
                    candidatura.idCandidatura(),
                    candidatura.nome(),
                    candidatura.cognome(),
                    competenzeVolontario,
                    mezziVolontario,
                    distanzaKm,
                    competenzeRichiestePossedute,
                    competenzeRichiestePosseduteElenco));
        }

        candidature.sort(creaComparatore());
        return Optional.of(new PaginaCandidatureNeed(need, candidature));
    }

    private void verificaAmministratore(final String emailAmministratore) {
        if (emailAmministratore == null
                || emailAmministratore.isBlank()
                || !utenteDao.existsPublicAdministratorByEmail(emailAmministratore)) {
            throw new AccessDeniedException(
                    "Solo un pubblico amministratore può visualizzare le candidature.");
        }
    }

    private int contaCompetenzeRichiestePossedute(
            final List<String> richieste,
            final List<String> possedute) {
        return competenzeRichiestePossedute(richieste, possedute).size();
    }

    private List<String> competenzeRichiestePossedute(
            final List<String> richieste,
            final List<String> possedute) {
        final List<String> risultate = new ArrayList<>();
        for (String richiesta : richieste) {
            if (richiesta != null
                    && possedute.stream()
                            .anyMatch(posseduta ->
                                    posseduta != null
                                            && posseduta.equalsIgnoreCase(richiesta))) {
                risultate.add(richiesta);
            }
        }
        return risultate;
    }

    private Double calcolaDistanza(
            final Optional<Coordinate> coordinateNeed,
            final String posizioneRiferimento) {
        if (coordinateNeed.isEmpty()) {
            return null;
        }
        final Optional<String> capVolontario =
                EstrazioneCap.estrai(posizioneRiferimento);
        if (capVolontario.isEmpty()) {
            return null;
        }
        final Optional<Coordinate> coordinateVolontario =
                zonaCapDao.findCoordinatesByCap(capVolontario.orElseThrow());
        if (coordinateVolontario.isEmpty()) {
            return null;
        }
        return distanzaService.calcolaDistanzaKm(
                coordinateNeed.orElseThrow(),
                coordinateVolontario.orElseThrow());
    }

    private Comparator<CandidaturaInValutazione> creaComparatore() {
        return (prima, seconda) -> {
            final int distanza = comparaDistanze(prima.distanzaKm(), seconda.distanzaKm());
            if (distanza != 0) {
                return distanza;
            }
            final int competenze = Integer.compare(
                    seconda.numeroCompetenzeRichiestePossedute(),
                    prima.numeroCompetenzeRichiestePossedute());
            if (competenze != 0) {
                return competenze;
            }
            final int cognome = comparaTesto(prima.cognome(), seconda.cognome());
            if (cognome != 0) {
                return cognome;
            }
            final int nome = comparaTesto(prima.nome(), seconda.nome());
            if (nome != 0) {
                return nome;
            }
            return Long.compare(prima.idCandidatura(), seconda.idCandidatura());
        };
    }

    private int comparaDistanze(final Double prima, final Double seconda) {
        if (prima == null && seconda == null) {
            return 0;
        }
        if (prima == null) {
            return 1;
        }
        if (seconda == null) {
            return -1;
        }
        return Double.compare(prima, seconda);
    }

    private int comparaTesto(final String primo, final String secondo) {
        final String primoNormalizzato = primo == null
                ? "" : primo.toLowerCase(Locale.ITALIAN);
        final String secondoNormalizzato = secondo == null
                ? "" : secondo.toLowerCase(Locale.ITALIAN);
        return primoNormalizzato.compareTo(secondoNormalizzato);
    }
}
