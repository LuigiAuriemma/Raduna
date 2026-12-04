package it.unisa.c16.raduna.service;

import it.unisa.c16.raduna.control.DatiNeedControl;
import it.unisa.c16.raduna.model.Candidatura;
import it.unisa.c16.raduna.model.DettaglioNeed;
import it.unisa.c16.raduna.model.DettaglioPartecipazione;
import it.unisa.c16.raduna.model.PartecipazioneNeed;
import it.unisa.c16.raduna.model.RiepilogoPartecipazioni;
import it.unisa.c16.raduna.storage.CandidaturaDAO;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class VisualizzazionePartecipazioniService {

    private static final String STATO_IN_ATTESA = "IN ATTESA DI VALUTAZIONE";
    private static final String STATO_ACCETTATA = "ACCETTATA";

    private final CandidaturaDAO candidaturaDAO;
    private final VisualizzazioneNeedService visualizzazioneNeedService;
    private final DatiNeedControl datiNeedControl;

    public VisualizzazionePartecipazioniService(
            final CandidaturaDAO candidaturaDAO,
            final VisualizzazioneNeedService visualizzazioneNeedService,
            final DatiNeedControl datiNeedControl) {
        this.candidaturaDAO = candidaturaDAO;
        this.visualizzazioneNeedService = visualizzazioneNeedService;
        this.datiNeedControl = datiNeedControl;
    }

    @Transactional(readOnly = true)
    public RiepilogoPartecipazioni visualizzaPartecipazioni(final String emailVolontario) {
        if (emailVolontario == null || emailVolontario.isBlank()) {
            throw new IllegalArgumentException("L'email del volontario è obbligatoria.");
        }

        final List<PartecipazioneNeed> inCorso = new ArrayList<>();
        final List<PartecipazioneNeed> completate = new ArrayList<>();
        final List<PartecipazioneNeed> partecipazioni =
                candidaturaDAO.findPartecipazioniByVolontario(emailVolontario.trim());

        for (final PartecipazioneNeed partecipazione : partecipazioni) {
            final String statoNeed = normalizzaStatoNeed(partecipazione.statoNeed());
            if ("aperto".equals(statoNeed) || "coperto".equals(statoNeed)) {
                inCorso.add(partecipazione);
            } else if ("chiuso".equals(statoNeed)) {
                completate.add(partecipazione);
            } else {
                throw new IllegalStateException(
                        "Stato del Need non riconosciuto: " + partecipazione.statoNeed());
            }
        }

        return new RiepilogoPartecipazioni(inCorso, completate);
    }

    @Transactional(readOnly = true)
    public Optional<DettaglioPartecipazione> visualizzaDettaglioPartecipazione(
            final long idCandidatura,
            final String emailVolontario) {
        if (idCandidatura <= 0 || emailVolontario == null || emailVolontario.isBlank()) {
            return Optional.empty();
        }

        final Optional<Candidatura> candidaturaOptional =
                candidaturaDAO.findByIdAndVolunteerEmail(
                        idCandidatura,
                        emailVolontario.trim());
        if (candidaturaOptional.isEmpty()) {
            return Optional.empty();
        }

        final Candidatura candidatura = candidaturaOptional.orElseThrow();
        if (candidatura.idNeed() == null) {
            throw new IllegalStateException(
                    "La candidatura non è associata a un Need.");
        }
        final DettaglioNeed need = visualizzazioneNeedService
                .visualizzaDettagliNeed(candidatura.idNeed())
                .orElseThrow(() -> new IllegalStateException(
                        "Il Need associato alla candidatura non è disponibile."));

        return Optional.of(new DettaglioPartecipazione(
                candidatura.idCandidatura(),
                need,
                candidatura.stato(),
                candidatura.dataOraCheckIn(),
                candidatura.dataOraCheckOut(),
                candidatura.puntiOttenuti(),
                isAnnullabile(candidatura.stato(), need.stato())));
    }

    @Transactional
    public boolean annullaPartecipazione(
            final long idCandidatura,
            final String emailVolontario) {
        if (idCandidatura <= 0 || emailVolontario == null || emailVolontario.isBlank()) {
            return false;
        }

        final String email = emailVolontario.trim();
        final Optional<Candidatura> candidaturaOptional =
                candidaturaDAO.findByIdAndVolunteerEmail(idCandidatura, email);
        if (candidaturaOptional.isEmpty()) {
            return false;
        }

        final Candidatura candidaturaIniziale = candidaturaOptional.orElseThrow();
        final String stato = normalizzaStatoCandidatura(candidaturaIniziale.stato());
        if (STATO_ACCETTATA.equals(stato)) {
            if (candidaturaIniziale.idNeed() == null) {
                throw new AnnullamentoPartecipazioneException(
                        "La candidatura non è associata a un Need.");
            }
            try {
                datiNeedControl.registraAnnullamentoAssegnazione(
                        candidaturaIniziale.idNeed());
            } catch (IllegalStateException exception) {
                throw new AnnullamentoPartecipazioneException(
                        "Il Need non è più attivo o non risulta una copertura da aggiornare.",
                        exception);
            }
        } else if (isStatoInAttesa(stato)) {
            if (candidaturaIniziale.idNeed() == null
                    || datiNeedControl.visualizzaCopertura(candidaturaIniziale.idNeed())
                            .filter(copertura -> "aperto".equalsIgnoreCase(copertura.stato())
                                    || "coperto".equalsIgnoreCase(copertura.stato()))
                            .isEmpty()) {
                throw new AnnullamentoPartecipazioneException(
                        "Il Need non è più attivo e la candidatura non può essere annullata.");
            }
        } else {
            throw new AnnullamentoPartecipazioneException(
                    "La partecipazione non può essere annullata nello stato attuale.");
        }

        final Candidatura candidatura = candidaturaDAO
                .findByIdAndVolunteerEmailForUpdate(idCandidatura, email)
                .orElseThrow(() -> new AnnullamentoPartecipazioneException(
                        "La partecipazione non è più disponibile."));
        if (!candidaturaIniziale.stato().equals(candidatura.stato())) {
            throw new AnnullamentoPartecipazioneException(
                    "Lo stato della partecipazione è cambiato. Aggiorna la pagina e riprova.");
        }
        if (!isStatoAnnullabile(stato)) {
            throw new AnnullamentoPartecipazioneException(
                    "La partecipazione non può essere annullata nello stato attuale.");
        }

        if (candidaturaDAO.annullaCandidatura(
                idCandidatura,
                email,
                candidatura.stato()) != 1) {
            throw new AnnullamentoPartecipazioneException(
                    "Lo stato della partecipazione è cambiato. Aggiorna la pagina e riprova.");
        }
        return true;
    }

    private String normalizzaStatoNeed(final String statoNeed) {
        if (statoNeed == null || statoNeed.isBlank()) {
            throw new IllegalStateException("Lo stato del Need non è disponibile.");
        }
        return statoNeed.trim().toLowerCase(Locale.ROOT);
    }

    private boolean isAnnullabile(final String statoCandidatura, final String statoNeed) {
        final String statoNormalizzato = normalizzaStatoCandidatura(statoCandidatura);
        final String statoNeedNormalizzato = normalizzaStatoNeed(statoNeed);
        return ("aperto".equals(statoNeedNormalizzato)
                || "coperto".equals(statoNeedNormalizzato))
                && isStatoAnnullabile(statoNormalizzato);
    }

    private boolean isStatoAnnullabile(final String statoNormalizzato) {
        return isStatoInAttesa(statoNormalizzato)
                || STATO_ACCETTATA.equals(statoNormalizzato);
    }

    private boolean isStatoInAttesa(final String statoNormalizzato) {
        return STATO_IN_ATTESA.equals(statoNormalizzato)
                || "IN_ATTESA".equals(statoNormalizzato);
    }

    private String normalizzaStatoCandidatura(final String stato) {
        if (stato == null || stato.isBlank()) {
            throw new IllegalStateException("Lo stato della candidatura non è disponibile.");
        }
        return stato.trim().toUpperCase(Locale.ROOT);
    }
}
