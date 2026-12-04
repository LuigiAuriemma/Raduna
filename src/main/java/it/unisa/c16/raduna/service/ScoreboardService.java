package it.unisa.c16.raduna.service;

import it.unisa.c16.raduna.model.Candidatura;
import it.unisa.c16.raduna.model.Need;
import it.unisa.c16.raduna.model.VoceScoreboard;
import it.unisa.c16.raduna.storage.CandidaturaDAO;
import it.unisa.c16.raduna.storage.CategoriaDao;
import java.util.List;
import java.util.Locale;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ScoreboardService implements NeedObserver {

    private final CandidaturaDAO candidaturaDAO;
    private final CategoriaDao categoriaDao;

    public ScoreboardService(
            final CandidaturaDAO candidaturaDAO,
            final CategoriaDao categoriaDao) {
        this.candidaturaDAO = candidaturaDAO;
        this.categoriaDao = categoriaDao;
    }

    @Transactional(readOnly = true)
    public List<VoceScoreboard> visualizzaScoreboard() {
        return List.copyOf(candidaturaDAO.recuperaClassificaGenerale());
    }

    @Transactional(readOnly = true)
    public List<String> categorieDisponibili() {
        return List.copyOf(categoriaDao.findAll());
    }

    @Transactional(readOnly = true)
    public List<VoceScoreboard> filtraScoreboardPerCategoria(final String categoria) {
        final String categoriaNormalizzata = categoria == null ? "" : categoria.trim();
        if (categoriaNormalizzata.isEmpty()) {
            throw new FiltroScoreboardException("Seleziona una categoria.");
        }
        if (!categoriaDao.existsByName(categoriaNormalizzata)) {
            throw new FiltroScoreboardException("La categoria selezionata non è valida.");
        }
        return List.copyOf(
                candidaturaDAO.recuperaClassificaPerCategoria(categoriaNormalizzata));
    }

    @Override
    @Transactional
    public void onNeedClosed(
            final List<Candidatura> candidature,
            final String gravitaNeed) {
        assegnaPuntiVolontari(candidature, gravitaNeed);
    }

    @Override
    @Transactional
    public void onNeedClosed(final Need need) {
        onNeedClosed(need.candidature(), need.gravita());
    }

    @Transactional
    public void assegnaPuntiVolontari(
            final List<Candidatura> candidature,
            final String gravitaNeed) {
        if (candidature == null) {
            throw new IllegalArgumentException("La lista delle candidature non può essere null.");
        }

        final int punti = puntiPerGravita(gravitaNeed);

        for (final Candidatura candidatura : candidature) {
            if (candidatura == null) {
                throw new IllegalArgumentException("La lista non può contenere candidature null.");
            }
            if (candidatura.dataOraCheckIn() == null
                    && candidatura.dataOraCheckOut() != null) {
                throw new IllegalArgumentException(
                        "Non può esistere un check-out senza check-in.");
            }
            if (candidatura.dataOraCheckIn() != null
                    && candidatura.dataOraCheckOut() != null
                    && candidatura.dataOraCheckOut().isBefore(candidatura.dataOraCheckIn())) {
                throw new IllegalArgumentException(
                        "Il check-out non può precedere il check-in.");
            }
            if (candidatura.dataOraCheckIn() != null
                    && candidatura.dataOraCheckOut() != null
                    && (candidatura.idCandidatura() == null
                    || candidatura.idCandidatura() <= 0)) {
                throw new IllegalArgumentException(
                        "La candidatura idonea deve avere un ID valido.");
            }
        }

        for (final Candidatura candidatura : candidature) {
            if (candidatura.dataOraCheckIn() != null
                    && candidatura.dataOraCheckOut() != null) {
                final int righeAggiornate = candidaturaDAO.aggiornaPuntiOttenuti(
                        candidatura.idCandidatura(), punti);
                if (righeAggiornate != 1) {
                    throw new IllegalStateException(
                            "Impossibile aggiornare i punti della candidatura "
                                    + candidatura.idCandidatura() + ".");
                }
            }
        }
    }

    private int puntiPerGravita(final String gravitaNeed) {
        if (gravitaNeed == null) {
            throw new GravitaInattesaException("La gravità del Need non può essere null.");
        }

        final String gravitaNormalizzata = gravitaNeed.trim().toUpperCase(Locale.ROOT);
        return switch (gravitaNormalizzata) {
            case "ALTA" -> 30;
            case "MEDIA" -> 20;
            case "BASSA" -> 10;
            default -> throw new GravitaInattesaException(
                    "Gravità del Need non valida: " + gravitaNormalizzata + ".");
        };
    }
}
