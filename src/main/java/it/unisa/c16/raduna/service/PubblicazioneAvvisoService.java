package it.unisa.c16.raduna.service;

import it.unisa.c16.raduna.model.EmergenzaAttiva;
import it.unisa.c16.raduna.storage.AvvisoDao;
import it.unisa.c16.raduna.storage.EmergenzaDao;
import it.unisa.c16.raduna.storage.UtenteDao;
import java.util.List;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class PubblicazioneAvvisoService {

    private static final int TITOLO_MIN_LENGTH = 2;
    private static final int TITOLO_MAX_LENGTH = 45;
    private static final int TESTO_MAX_LENGTH = 1000;
    private static final String ID_EMERGENZA_NON_VALIDO =
            "L'emergenza selezionata non è attiva o non è gestita dal tuo ente.";

    private final UtenteDao utenteDao;
    private final EmergenzaDao emergenzaDao;
    private final AvvisoDao avvisoDao;

    public PubblicazioneAvvisoService(
            final UtenteDao utenteDao,
            final EmergenzaDao emergenzaDao,
            final AvvisoDao avvisoDao) {
        this.utenteDao = utenteDao;
        this.emergenzaDao = emergenzaDao;
        this.avvisoDao = avvisoDao;
    }

    @Transactional(readOnly = true)
    public List<EmergenzaAttiva> emergenzeAttive(final String emailAmministratore) {
        verificaAmministratore(emailAmministratore);
        return List.copyOf(emergenzaDao.findActiveByAdminEmail(emailAmministratore));
    }

    @Transactional
    public void pubblica(
            final String emailAmministratore,
            final AvvisoPubblicazioneFormData formData) {
        verificaAmministratore(emailAmministratore);

        final String titolo = normalizza(formData.titolo());
        final String testo = normalizzaTesto(formData.testo());
        validaTitolo(titolo);
        validaTesto(testo);

        final long idEmergenza = validaIdEmergenza(formData.idEmergenza());
        emergenzaDao.findActiveByIdAndAdminEmailForUpdate(
                        idEmergenza, emailAmministratore)
                .orElseThrow(() -> new PubblicazioneAvvisoException(
                        "idEmergenza", ID_EMERGENZA_NON_VALIDO));

        avvisoDao.insert(titolo, testo, idEmergenza);
    }

    private void verificaAmministratore(final String emailAmministratore) {
        if (emailAmministratore == null
                || emailAmministratore.isBlank()
                || !utenteDao.existsPublicAdministratorByEmail(emailAmministratore)) {
            throw new AccessDeniedException(
                    "Solo un pubblico amministratore può pubblicare un avviso.");
        }
    }

    private void validaTitolo(final String titolo) {
        if (titolo.length() < TITOLO_MIN_LENGTH || titolo.length() > TITOLO_MAX_LENGTH) {
            throw new PubblicazioneAvvisoException(
                    "titolo", "Il titolo deve contenere da 2 a 45 caratteri.");
        }
    }

    private void validaTesto(final String testo) {
        if (testo.isEmpty() || testo.length() > TESTO_MAX_LENGTH) {
            throw new PubblicazioneAvvisoException(
                    "testo", "Il testo deve contenere da 1 a 1000 caratteri.");
        }
    }

    private long validaIdEmergenza(final String valore) {
        final String idNormalizzato = normalizza(valore);
        if (idNormalizzato.isEmpty()) {
            throw new PubblicazioneAvvisoException(
                    "idEmergenza", "Seleziona un'emergenza attiva.");
        }
        final long idEmergenza;
        try {
            idEmergenza = Long.parseLong(idNormalizzato);
        } catch (NumberFormatException exception) {
            throw new PubblicazioneAvvisoException(
                    "idEmergenza", ID_EMERGENZA_NON_VALIDO);
        }
        if (idEmergenza <= 0) {
            throw new PubblicazioneAvvisoException(
                    "idEmergenza", ID_EMERGENZA_NON_VALIDO);
        }
        return idEmergenza;
    }

    private String normalizzaTesto(final String valore) {
        return valore == null
                ? ""
                : valore.replace("\r\n", "\n").replace('\r', '\n').strip();
    }

    private String normalizza(final String valore) {
        return valore == null ? "" : valore.strip();
    }

    public record AvvisoPubblicazioneFormData(
            String idEmergenza,
            String titolo,
            String testo) {
    }
}
