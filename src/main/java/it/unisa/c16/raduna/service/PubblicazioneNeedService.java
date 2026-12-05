package it.unisa.c16.raduna.service;

import it.unisa.c16.raduna.model.EmergenzaAttiva;
import it.unisa.c16.raduna.model.DatiNeedValidi;
import it.unisa.c16.raduna.model.NeedDaPubblicare;
import it.unisa.c16.raduna.storage.EmergenzaDao;
import it.unisa.c16.raduna.storage.NeedDao;
import it.unisa.c16.raduna.storage.UtenteDao;
import java.util.List;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class PubblicazioneNeedService {

    private final UtenteDao utenteDao;
    private final EmergenzaDao emergenzaDao;
    private final NeedDao needDao;
    private final ValidazioneDatiNeed validazioneDatiNeed;

    public PubblicazioneNeedService(
            final UtenteDao utenteDao,
            final EmergenzaDao emergenzaDao,
            final NeedDao needDao,
            final ValidazioneDatiNeed validazioneDatiNeed) {
        this.utenteDao = utenteDao;
        this.emergenzaDao = emergenzaDao;
        this.needDao = needDao;
        this.validazioneDatiNeed = validazioneDatiNeed;
    }

    @Transactional(readOnly = true)
    public List<EmergenzaAttiva> emergenzeAttive(final String emailAmministratore) {
        verificaAmministratore(emailAmministratore);
        return List.copyOf(emergenzaDao.findActiveByAdminEmail(emailAmministratore));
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

    @Transactional(readOnly = true)
    public NeedDaPubblicare prepara(
            final String emailAmministratore,
            final NeedPubblicazioneFormData formData) {
        return valida(emailAmministratore, formData, false);
    }

    @Transactional
    public long pubblica(
            final String emailAmministratore,
            final NeedPubblicazioneFormData formData) {
        NeedDaPubblicare need = valida(emailAmministratore, formData, true);
        return needDao.insertPublished(need);
    }

    private NeedDaPubblicare valida(
            final String emailAmministratore,
            final NeedPubblicazioneFormData formData,
            final boolean bloccaEmergenza) {
        verificaAmministratore(emailAmministratore);

        DatiNeedValidi dati;
        try {
            dati = validazioneDatiNeed.valida(
                    formData.nome(),
                    formData.indirizzoIntervento(),
                    formData.descrizione(),
                    formData.gravita(),
                    formData.competenzeRichieste(),
                    formData.mezziRichiesti(),
                    formData.numeroVolontariRichiesti());
        } catch (DatiNeedNonValidiException exception) {
            throw new PubblicazioneNeedException(
                    exception.getCampo(), exception.getMessage());
        }

        if (formData.idEmergenza() == null) {
            throw new PubblicazioneNeedException(
                    "idEmergenza", "Seleziona un'emergenza attiva.");
        }
        final EmergenzaAttiva emergenza = (bloccaEmergenza
                ? emergenzaDao.findActiveByIdAndAdminEmailForUpdate(
                        formData.idEmergenza(), emailAmministratore)
                : emergenzaDao.findActiveByIdAndAdminEmail(
                        formData.idEmergenza(), emailAmministratore))
                .orElseThrow(() -> new PubblicazioneNeedException(
                        "idEmergenza",
                        "L'emergenza selezionata non è attiva o non è gestita dal tuo ente."));

        return new NeedDaPubblicare(
                emergenza.idEmergenza(),
                emergenza.nome(),
                dati.nome(),
                dati.indirizzoIntervento(),
                dati.cap(),
                dati.descrizione(),
                dati.gravita(),
                dati.competenzeRichieste(),
                dati.mezziRichiesti(),
                dati.numeroVolontariRichiesti());
    }

    private void verificaAmministratore(final String emailAmministratore) {
        if (emailAmministratore == null
                || emailAmministratore.isBlank()
                || !utenteDao.existsPublicAdministratorByEmail(emailAmministratore)) {
            throw new AccessDeniedException(
                    "Solo un pubblico amministratore può pubblicare un Need.");
        }
    }

    public record NeedPubblicazioneFormData(
            Long idEmergenza,
            String nome,
            String indirizzoIntervento,
            String descrizione,
            String gravita,
            List<String> competenzeRichieste,
            List<String> mezziRichiesti,
            String numeroVolontariRichiesti) {

        public NeedPubblicazioneFormData {
            competenzeRichieste = competenzeRichieste == null
                    ? List.of()
                    : List.copyOf(competenzeRichieste);
            mezziRichiesti = mezziRichiesti == null
                    ? List.of()
                    : List.copyOf(mezziRichiesti);
        }
    }
}
