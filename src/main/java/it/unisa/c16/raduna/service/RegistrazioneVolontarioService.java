package it.unisa.c16.raduna.service;

import it.unisa.c16.raduna.model.Volontario;
import it.unisa.c16.raduna.storage.UtenteDao;
import it.unisa.c16.raduna.storage.VolontarioDao;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.regex.Pattern;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Transactional;

@Service
public class RegistrazioneVolontarioService {

    private static final Pattern EMAIL_PATTERN = Pattern.compile(
            "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$");
    private static final Pattern PASSWORD_PATTERN = Pattern.compile("^\\S+$");
    private static final int MAX_FIELD_LENGTH = 45;
    private static final int MAX_LIST_ITEM_LENGTH = 30;
    private static final int MAX_PASSWORD_LENGTH = 64;
    private static final int MAX_BCRYPT_BYTES = 72;

    private final UtenteDao utenteDao;
    private final VolontarioDao volontarioDao;
    private final PasswordEncoder passwordEncoder;

    public RegistrazioneVolontarioService(
            UtenteDao utenteDao,
            VolontarioDao volontarioDao,
            PasswordEncoder passwordEncoder) {
        this.utenteDao = utenteDao;
        this.volontarioDao = volontarioDao;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional(isolation = Isolation.READ_COMMITTED)
    public void registra(
            String email,
            String nome,
            String cognome,
            String password,
            String contattoEmergenza,
            String recapitoTelefonico,
            String raggioDisponibilita,
            String posizioneRiferimento,
            String competenze,
            String mezziPosseduti) {
        String emailNormalizzata = normalizza(email);
        String nomeNormalizzato = normalizza(nome);
        String cognomeNormalizzato = normalizza(cognome);
        String contattoNormalizzato = normalizza(contattoEmergenza);
        String recapitoNormalizzato = normalizza(recapitoTelefonico);
        String posizioneNormalizzata = normalizza(posizioneRiferimento);

        validaEmail(emailNormalizzata);
        validaNome("nome", nomeNormalizzato, "Nome");
        validaNome("cognome", cognomeNormalizzato, "Cognome");
        validaContatto("contattoEmergenza", contattoNormalizzato, "Contatto di emergenza");
        validaContatto("recapitoTelefonico", recapitoNormalizzato, "Recapito telefonico");
        validaPosizione(posizioneNormalizzata);
        int raggio = parseRaggio(raggioDisponibilita);
        validaPassword(password);
        List<String> competenzeNormalizzate = parseLista("competenze", competenze);
        List<String> mezziNormalizzati = parseLista("mezziPosseduti", mezziPosseduti);

        if (utenteDao.existsByEmail(emailNormalizzata)) {
            throw new RegistrazioneException("email", "Email già registrata.");
        }

        Volontario volontario = new Volontario(
                emailNormalizzata,
                nomeNormalizzato,
                cognomeNormalizzato,
                passwordEncoder.encode(password),
                contattoNormalizzato,
                recapitoNormalizzato,
                raggio,
                posizioneNormalizzata,
                competenzeNormalizzate,
                mezziNormalizzati,
                false,
                false);
        try {
            volontarioDao.insert(volontario);
        } catch (DuplicateKeyException exception) {
            if (utenteDao.existsByEmail(emailNormalizzata)) {
                throw new RegistrazioneException("email", "Email già registrata.");
            }
            throw exception;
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

    private void validaContatto(String campo, String valore, String etichetta) {
        if (valore.isBlank()) {
            throw new RegistrazioneException(campo, etichetta + " obbligatorio.");
        }
        if (valore.length() > MAX_FIELD_LENGTH) {
            throw new RegistrazioneException(
                    campo, etichetta + " non può superare 45 caratteri.");
        }
    }

    private void validaPosizione(String posizione) {
        if (posizione.isBlank()) {
            throw new RegistrazioneException(
                    "posizioneRiferimento", "La posizione di riferimento è obbligatoria.");
        }
    }

    private int parseRaggio(String valore) {
        String raggioNormalizzato = normalizza(valore);
        try {
            int raggio = Integer.parseInt(raggioNormalizzato);
            if (raggio <= 0) {
                throw new RegistrazioneException(
                        "raggioDisponibilita", "Il raggio di disponibilità deve essere positivo.");
            }
            return raggio;
        } catch (NumberFormatException exception) {
            throw new RegistrazioneException(
                    "raggioDisponibilita", "Inserisci un raggio di disponibilità valido.");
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

    private List<String> parseLista(String campo, String valori) {
        String valoriNormalizzati = normalizza(valori);
        if (valoriNormalizzati.isBlank()) {
            return List.of();
        }

        LinkedHashSet<String> elementi = new LinkedHashSet<>();
        for (String valore : valoriNormalizzati.split(",")) {
            String elemento = valore.strip();
            if (elemento.isEmpty()) {
                continue;
            }
            if (elemento.length() > MAX_LIST_ITEM_LENGTH) {
                throw new RegistrazioneException(
                        campo, "Ogni elemento non può superare 30 caratteri.");
            }
            elementi.add(elemento);
        }
        return new ArrayList<>(elementi);
    }

    private String normalizza(String valore) {
        return valore == null ? "" : valore.strip();
    }
}
