package it.unisa.c16.raduna.service;

import it.unisa.c16.raduna.model.DatiEmergenza;
import it.unisa.c16.raduna.model.MonitoraggioNeed;
import it.unisa.c16.raduna.model.NeedValutazione;
import it.unisa.c16.raduna.model.RiepilogoEmergenza;
import it.unisa.c16.raduna.storage.EmergenzaDao;
import it.unisa.c16.raduna.storage.UtenteDao;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class GestioneEmergenzeService {

    private static final String STATO_ATTIVA = "attiva";
    private static final String STATO_CHIUSA = "chiusa";
    private static final int MAX_NOME_LENGTH = 45;

    private final EmergenzaDao emergenzaDao;
    private final UtenteDao utenteDao;
    private final VerificaNeedEmergenza verificaNeedEmergenza;

    public GestioneEmergenzeService(
            final EmergenzaDao emergenzaDao,
            final UtenteDao utenteDao,
            final VerificaNeedEmergenza verificaNeedEmergenza) {
        this.emergenzaDao = emergenzaDao;
        this.utenteDao = utenteDao;
        this.verificaNeedEmergenza = verificaNeedEmergenza;
    }

    @Transactional(readOnly = true)
    public DatiEmergenza emergenzaPerModifica(
            final long idEmergenza,
            final String emailAmministratore) {
        return emergenzaAttiva(idEmergenza, emailAmministratore);
    }

    @Transactional(readOnly = true)
    public DatiEmergenza emergenzaAttiva(
            final long idEmergenza,
            final String emailAmministratore) {
        final DatiEmergenza emergenza =
                trovaEmergenzaGestita(idEmergenza, emailAmministratore);
        verificaAttiva(emergenza);
        return emergenza;
    }

    @Transactional
    public void modificaEmergenza(
            final long idEmergenza,
            final String emailAmministratore,
            final String nome,
            final String areaGeografica,
            final String dataInizio) {
        verificaAmministratore(emailAmministratore);
        final DatiEmergenza emergenza = emergenzaDao
                .findManagedByIdAndAdminEmailForUpdate(
                        idEmergenza, emailAmministratore)
                .orElseThrow(() -> new AccessDeniedException(
                        "L'emergenza non appartiene al tuo ente."));
        verificaAttiva(emergenza);

        final String nomeNormalizzato = normalizza(nome);
        final String areaNormalizzata = normalizza(areaGeografica);
        validaNome(nomeNormalizzato);
        validaAreaGeografica(areaNormalizzata);
        final LocalDate dataInizioValida = parseDataInizio(dataInizio);

        if (emergenza.nome().equals(nomeNormalizzato)
                && emergenza.areaGeografica().equals(areaNormalizzata)
                && emergenza.dataInizio().equals(dataInizioValida)) {
            return;
        }

        if (emergenzaDao.updateActive(
                idEmergenza,
                emailAmministratore,
                nomeNormalizzato,
                areaNormalizzata,
                dataInizioValida) != 1) {
            throw new GestioneEmergenzaException(
                    null, "L'emergenza è cambiata e non è stata modificata.");
        }
    }

    @Transactional(readOnly = true)
    public List<MonitoraggioNeed> monitoraggio(
            final long idEmergenza,
            final String emailAmministratore) {
        final DatiEmergenza emergenza =
                trovaEmergenzaGestita(idEmergenza, emailAmministratore);
        verificaAttiva(emergenza);
        return List.copyOf(
                emergenzaDao.findMonitoraggioNeeds(
                        idEmergenza, emailAmministratore));
    }

    @Transactional(readOnly = true)
    public RiepilogoEmergenza valutazioneFinale(
            final long idEmergenza,
            final String emailAmministratore) {
        final DatiEmergenza emergenza =
                trovaEmergenzaGestita(idEmergenza, emailAmministratore);
        if (!STATO_CHIUSA.equals(emergenza.stato())) {
            throw new GestioneEmergenzaException(
                    null, "La valutazione finale è disponibile dopo la chiusura.");
        }

        final List<NeedValutazione> needs =
                emergenzaDao.findNeedsForAssessment(
                        idEmergenza, emailAmministratore);
        final int needsCompletati = (int) needs.stream()
                .filter(need -> "chiuso".equals(need.stato()))
                .count();
        return new RiepilogoEmergenza(
                emergenza,
                needsCompletati,
                needs.size(),
                emergenzaDao.countEmployedVolunteers(
                        idEmergenza, emailAmministratore),
                needs);
    }

    @Transactional
    public void chiudiEmergenza(
            final long idEmergenza,
            final String emailAmministratore) {
        verificaAmministratore(emailAmministratore);
        final DatiEmergenza emergenza = emergenzaDao
                .findManagedByIdAndAdminEmailForUpdate(
                        idEmergenza, emailAmministratore)
                .orElseThrow(() -> new AccessDeniedException(
                        "L'emergenza non appartiene al tuo ente."));
        verificaAttiva(emergenza);

        if (!verificaNeedEmergenza.tuttiNeedChiusi(idEmergenza)) {
            throw new GestioneEmergenzaException(
                    null,
                    "L'emergenza non può essere chiusa finché tutti i Need "
                            + "associati non sono chiusi.");
        }
        if (emergenzaDao.closeActiveIfNeedsClosed(
                idEmergenza, emailAmministratore) != 1) {
            throw new GestioneEmergenzaException(
                    null,
                    "L'emergenza non è stata chiusa perché lo stato è cambiato "
                            + "o sono presenti Need non chiusi.");
        }
    }

    private DatiEmergenza trovaEmergenzaGestita(
            final long idEmergenza,
            final String emailAmministratore) {
        verificaAmministratore(emailAmministratore);
        return emergenzaDao.findManagedByIdAndAdminEmail(
                        idEmergenza, emailAmministratore)
                .orElseThrow(() -> new AccessDeniedException(
                        "L'emergenza non appartiene al tuo ente."));
    }

    private void verificaAmministratore(final String emailAmministratore) {
        if (emailAmministratore == null || emailAmministratore.isBlank()
                || !utenteDao.existsPublicAdministratorByEmail(emailAmministratore)) {
            throw new AccessDeniedException(
                    "Solo un pubblico amministratore può gestire un'emergenza.");
        }
    }

    private void verificaAttiva(final DatiEmergenza emergenza) {
        if (!STATO_ATTIVA.equals(emergenza.stato())) {
            throw new GestioneEmergenzaException(
                    null, "Questa operazione è disponibile solo per emergenze attive.");
        }
    }

    private void validaNome(final String nome) {
        if (nome.isBlank()) {
            throw new GestioneEmergenzaException("nome", "Il nome è obbligatorio.");
        }
        if (nome.length() > MAX_NOME_LENGTH) {
            throw new GestioneEmergenzaException(
                    "nome", "Il nome non può superare 45 caratteri.");
        }
    }

    private void validaAreaGeografica(final String areaGeografica) {
        if (areaGeografica.isBlank()) {
            throw new GestioneEmergenzaException(
                    "areaGeografica", "L'area geografica è obbligatoria.");
        }
    }

    private LocalDate parseDataInizio(final String dataInizio) {
        final String valoreNormalizzato = normalizza(dataInizio);
        if (valoreNormalizzato.isBlank()) {
            throw new GestioneEmergenzaException(
                    "dataInizio", "La data di inizio è obbligatoria.");
        }
        try {
            return LocalDate.parse(valoreNormalizzato);
        } catch (DateTimeParseException exception) {
            throw new GestioneEmergenzaException(
                    "dataInizio", "Inserisci una data di inizio valida.");
        }
    }

    private String normalizza(final String valore) {
        return valore == null ? "" : valore.strip();
    }
}
