package it.unisa.c16.raduna.service;

import it.unisa.c16.raduna.model.DatiNeedValidi;
import it.unisa.c16.raduna.model.NeedDaModificare;
import it.unisa.c16.raduna.storage.NeedDao;
import it.unisa.c16.raduna.storage.UtenteDao;
import java.util.List;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ModificaNeedService {

    private static final String STATO_APERTO = "aperto";
    private static final String STATO_COPERTO = "coperto";

    private final NeedDao needDao;
    private final UtenteDao utenteDao;
    private final ValidazioneDatiNeed validazioneDatiNeed;

    public ModificaNeedService(
            final NeedDao needDao,
            final UtenteDao utenteDao,
            final ValidazioneDatiNeed validazioneDatiNeed) {
        this.needDao = needDao;
        this.utenteDao = utenteDao;
        this.validazioneDatiNeed = validazioneDatiNeed;
    }

    @Transactional(readOnly = true)
    public NeedDaModificare caricaModulo(
            final long idNeed,
            final String emailAmministratore) {
        verificaAmministratore(emailAmministratore);
        return trovaNeedAttivo(idNeed, emailAmministratore);
    }

    @Transactional(readOnly = true)
    public NeedDaModificare prepara(
            final long idNeed,
            final String emailAmministratore,
            final NeedModificaFormData formData) {
        verificaAmministratore(emailAmministratore);
        NeedDaModificare need = trovaNeedAttivo(idNeed, emailAmministratore);
        DatiNeedValidi dati = valida(formData);
        verificaNumeroVolontari(
                dati.numeroVolontariRichiesti(), need.numeroVolontariAssegnati());
        return creaRiepilogo(need, dati);
    }

    @Transactional
    public void conferma(
            final long idNeed,
            final String emailAmministratore,
            final NeedModificaFormData formData) {
        verificaAmministratore(emailAmministratore);
        NeedDaModificare need = needDao.findNeedForModificationForUpdate(
                        idNeed, emailAmministratore)
                .orElseThrow(ModificaNeedService::needNonModificabile);
        DatiNeedValidi dati = valida(formData);
        verificaNumeroVolontari(
                dati.numeroVolontariRichiesti(), need.numeroVolontariAssegnati());

        String nuovoStato = dati.numeroVolontariRichiesti()
                == need.numeroVolontariAssegnati()
                ? STATO_COPERTO
                : STATO_APERTO;
        needDao.updateNeedForAdmin(
                idNeed,
                emailAmministratore,
                dati.nome(),
                dati.indirizzoIntervento(),
                dati.cap(),
                dati.descrizione(),
                dati.gravita(),
                dati.numeroVolontariRichiesti(),
                nuovoStato);
        needDao.replaceRequiredCompetenciesAndMeans(
                idNeed, dati.competenzeRichieste(), dati.mezziRichiesti());
    }

    public List<String> gravitaAmmesse() {
        return validazioneDatiNeed.gravitaAmmesse();
    }

    public List<String> competenzeAmmesse() {
        return validazioneDatiNeed.competenzeAmmesse();
    }

    public List<String> mezziAmmessi() {
        return validazioneDatiNeed.mezziAmmessi();
    }

    private NeedDaModificare trovaNeedAttivo(
            final long idNeed,
            final String emailAmministratore) {
        return needDao.findNeedForModification(idNeed, emailAmministratore)
                .orElseThrow(ModificaNeedService::needNonModificabile);
    }

    private DatiNeedValidi valida(final NeedModificaFormData formData) {
        try {
            return validazioneDatiNeed.valida(
                    formData.nome(),
                    formData.indirizzoIntervento(),
                    formData.descrizione(),
                    formData.gravita(),
                    formData.competenzeRichieste(),
                    formData.mezziRichiesti(),
                    formData.numeroVolontariRichiesti());
        } catch (DatiNeedNonValidiException exception) {
            throw new ModificaNeedException(
                    exception.getCampo(), exception.getMessage());
        }
    }

    private NeedDaModificare creaRiepilogo(
            final NeedDaModificare need,
            final DatiNeedValidi dati) {
        String nuovoStato = dati.numeroVolontariRichiesti()
                == need.numeroVolontariAssegnati()
                ? STATO_COPERTO
                : STATO_APERTO;
        return new NeedDaModificare(
                need.idNeed(),
                need.nomeEmergenza(),
                dati.nome(),
                dati.indirizzoIntervento(),
                dati.cap(),
                dati.descrizione(),
                dati.gravita(),
                dati.competenzeRichieste(),
                dati.mezziRichiesti(),
                dati.numeroVolontariRichiesti(),
                need.numeroVolontariAssegnati(),
                nuovoStato);
    }

    private void verificaNumeroVolontari(
            final int numeroVolontariRichiesti,
            final int numeroVolontariAssegnati) {
        if (numeroVolontariRichiesti < numeroVolontariAssegnati) {
            throw new ModificaNeedException(
                    "numeroVolontariRichiesti",
                    "Il numero di volontari richiesti non può essere inferiore "
                            + "a quello già assegnato.");
        }
    }

    private void verificaAmministratore(final String emailAmministratore) {
        if (emailAmministratore == null
                || emailAmministratore.isBlank()
                || !utenteDao.existsPublicAdministratorByEmail(emailAmministratore)) {
            throw new AccessDeniedException(
                    "Solo un pubblico amministratore può modificare un Need.");
        }
    }

    private static ModificaNeedException needNonModificabile() {
        return new ModificaNeedException(
                "idNeed",
                "Il Need non è stato trovato, non appartiene al tuo ente o non è attivo.");
    }

    public record NeedModificaFormData(
            String nome,
            String indirizzoIntervento,
            String descrizione,
            String gravita,
            List<String> competenzeRichieste,
            List<String> mezziRichiesti,
            String numeroVolontariRichiesti) {

        public NeedModificaFormData {
            competenzeRichieste = competenzeRichieste == null
                    ? List.of()
                    : List.copyOf(competenzeRichieste);
            mezziRichiesti = mezziRichiesti == null
                    ? List.of()
                    : List.copyOf(mezziRichiesti);
        }
    }
}
