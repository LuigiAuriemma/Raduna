package it.unisa.c16.raduna.service;

import it.unisa.c16.raduna.domain.EnteRegistrabile;
import it.unisa.c16.raduna.storage.EnteSottoscrittoreDao;
import it.unisa.c16.raduna.storage.UtenteDao;
import java.nio.charset.StandardCharsets;
import java.util.Optional;
import java.util.regex.Pattern;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Transactional;

@Service
public class RegistrazionePubblicoAmministratoreService {

    private static final Pattern EMAIL_PATTERN = Pattern.compile(
            "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$");
    private static final Pattern PASSWORD_PATTERN = Pattern.compile("^\\S+$");
    private static final int MAX_FIELD_LENGTH = 45;
    private static final int MAX_PASSWORD_LENGTH = 64;
    private static final int MAX_BCRYPT_BYTES = 72;

    private final EnteSottoscrittoreDao enteDao;
    private final UtenteDao utenteDao;
    private final PasswordEncoder passwordEncoder;

    public RegistrazionePubblicoAmministratoreService(
            EnteSottoscrittoreDao enteDao,
            UtenteDao utenteDao,
            PasswordEncoder passwordEncoder) {
        this.enteDao = enteDao;
        this.utenteDao = utenteDao;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional(isolation = Isolation.READ_COMMITTED)
    public void registra(
            String email,
            String nome,
            String cognome,
            String password,
            String codiceLicenza) {
        String emailNormalizzata = normalizza(email);
        String nomeNormalizzato = normalizza(nome);
        String cognomeNormalizzato = normalizza(cognome);
        String codiceNormalizzato = normalizza(codiceLicenza);

        validaEmail(emailNormalizzata);
        validaNome("nome", nomeNormalizzato, "Nome");
        validaNome("cognome", cognomeNormalizzato, "Cognome");
        validaCodiceLicenza(codiceNormalizzato);
        validaPassword(password);

        Optional<EnteRegistrabile> enteOptional =
                enteDao.findByCodiceLicenza(codiceNormalizzato);
        if (enteOptional.isEmpty()) {
            throw new RegistrazioneException(
                    "codiceLicenza", "Codice licenza non valido o non associato a un ente.");
        }

        EnteRegistrabile ente = enteOptional.orElseThrow();
        if (ente.amministratoreAssociato()) {
            throw new RegistrazioneException(
                    "codiceLicenza",
                    "Il codice licenza è già associato a un pubblico amministratore.");
        }
        if (utenteDao.existsByEmail(emailNormalizzata)) {
            throw new RegistrazioneException("email", "Email già registrata.");
        }

        String passwordHash = passwordEncoder.encode(password);
        try {
            utenteDao.insertPublicAdministrator(
                    emailNormalizzata,
                    nomeNormalizzato,
                    cognomeNormalizzato,
                    passwordHash,
                    ente.nome());
        } catch (DuplicateKeyException exception) {
            gestisciConflittoConcorrente(emailNormalizzata, ente.nome());
        }
    }

    private void validaEmail(String email) {
        if (email.isBlank()
                || email.length() < 6
                || email.length() > MAX_FIELD_LENGTH
                || !EMAIL_PATTERN.matcher(email).matches()) {
            throw new RegistrazioneException("email", "Inserisci un indirizzo email valido.");
        }
    }

    private void validaNome(String campo, String valore, String etichetta) {
        if (valore.isBlank()) {
            throw new RegistrazioneException(campo, etichetta + " obbligatorio.");
        }
        if (valore.length() > MAX_FIELD_LENGTH) {
            throw new RegistrazioneException(
                    campo, etichetta + " non può superare 45 caratteri.");
        }
    }

    private void validaCodiceLicenza(String codiceLicenza) {
        if (codiceLicenza.isBlank()) {
            throw new RegistrazioneException("codiceLicenza", "Il codice licenza è obbligatorio.");
        }
        if (codiceLicenza.length() > MAX_FIELD_LENGTH) {
            throw new RegistrazioneException(
                    "codiceLicenza", "Il codice licenza non può superare 45 caratteri.");
        }
    }

    private void validaPassword(String password) {
        if (password == null
                || password.length() < 8
                || password.length() > MAX_PASSWORD_LENGTH
                || !PASSWORD_PATTERN.matcher(password).matches()) {
            throw new RegistrazioneException(
                    "password", "La password deve contenere da 8 a 64 caratteri senza spazi.");
        }
        if (password.getBytes(StandardCharsets.UTF_8).length > MAX_BCRYPT_BYTES) {
            throw new RegistrazioneException("password", "Password troppo lunga.");
        }
    }

    private String normalizza(String valore) {
        return valore == null ? "" : valore.strip();
    }

    private void gestisciConflittoConcorrente(String email, String nomeEnte) {
        if (utenteDao.existsByEmail(email)) {
            throw new RegistrazioneException("email", "Email già registrata.");
        }
        if (utenteDao.existsPublicAdministratorForEnte(nomeEnte)) {
            throw new RegistrazioneException(
                    "codiceLicenza",
                    "Il codice licenza è già associato a un pubblico amministratore.");
        }
        throw new RegistrazioneException(
                "", "Registrazione non completata. Verifica i dati e riprova.");
    }
}
