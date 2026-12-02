package it.unisa.c16.raduna.service;

import it.unisa.c16.raduna.storage.CategoriaDao;
import it.unisa.c16.raduna.storage.EmergenzaDao;
import it.unisa.c16.raduna.storage.UtenteDao;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;

@Service
public class CreazioneEmergenzaService {

    private static final int MAX_FIELD_LENGTH = 45;

    private final UtenteDao utenteDao;
    private final CategoriaDao categoriaDao;
    private final EmergenzaDao emergenzaDao;

    public CreazioneEmergenzaService(
            UtenteDao utenteDao,
            CategoriaDao categoriaDao,
            EmergenzaDao emergenzaDao) {
        this.utenteDao = utenteDao;
        this.categoriaDao = categoriaDao;
        this.emergenzaDao = emergenzaDao;
    }

    public List<String> categorieDisponibili() {
        return categoriaDao.findAll();
    }

    public void verificaPubblicoAmministratore(String email) {
        if (email == null || email.isBlank()
                || !utenteDao.existsPublicAdministratorByEmail(email)) {
            throw new AccessDeniedException(
                    "Solo un pubblico amministratore può creare un'emergenza.");
        }
    }

    public void crea(
            String emailCreatore,
            String nome,
            String areaGeografica,
            String dataInizio,
            String nomeCategoria) {
        verificaPubblicoAmministratore(emailCreatore);

        String nomeNormalizzato = normalizza(nome);
        String areaNormalizzata = normalizza(areaGeografica);
        String categoriaNormalizzata = normalizza(nomeCategoria);

        validaNome(nomeNormalizzato);
        validaAreaGeografica(areaNormalizzata);
        validaCategoria(categoriaNormalizzata);
        LocalDate dataInizioValida = parseDataInizio(dataInizio);

        if (!categoriaDao.existsByName(categoriaNormalizzata)) {
            throw new CreazioneEmergenzaException(
                    "nomeCategoria", "La categoria indicata non è disponibile.");
        }

        emergenzaDao.insert(
                nomeNormalizzato,
                areaNormalizzata,
                dataInizioValida,
                categoriaNormalizzata,
                emailCreatore);
    }

    private void validaNome(String nome) {
        if (nome.isBlank()) {
            throw new CreazioneEmergenzaException("nome", "Il nome è obbligatorio.");
        }
        if (nome.length() > MAX_FIELD_LENGTH) {
            throw new CreazioneEmergenzaException(
                    "nome", "Il nome non può superare 45 caratteri.");
        }
    }

    private void validaAreaGeografica(String areaGeografica) {
        if (areaGeografica.isBlank()) {
            throw new CreazioneEmergenzaException(
                    "areaGeografica", "L'area geografica è obbligatoria.");
        }
    }

    private void validaCategoria(String nomeCategoria) {
        if (nomeCategoria.isBlank()) {
            throw new CreazioneEmergenzaException(
                    "nomeCategoria", "La categoria è obbligatoria.");
        }
        if (nomeCategoria.length() > MAX_FIELD_LENGTH) {
            throw new CreazioneEmergenzaException(
                    "nomeCategoria", "La categoria non può superare 45 caratteri.");
        }
    }

    private LocalDate parseDataInizio(String dataInizio) {
        String dataNormalizzata = normalizza(dataInizio);
        if (dataNormalizzata.isBlank()) {
            throw new CreazioneEmergenzaException(
                    "dataInizio", "La data di inizio è obbligatoria.");
        }

        try {
            return LocalDate.parse(dataNormalizzata);
        } catch (DateTimeParseException exception) {
            throw new CreazioneEmergenzaException(
                    "dataInizio", "Inserisci una data di inizio valida.");
        }
    }

    private String normalizza(String valore) {
        return valore == null ? "" : valore.strip();
    }
}
