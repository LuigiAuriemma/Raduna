package it.unisa.c16.raduna.service;

import it.unisa.c16.raduna.model.EmergenzaAttiva;
import it.unisa.c16.raduna.model.NeedDaPubblicare;
import it.unisa.c16.raduna.storage.EmergenzaDao;
import it.unisa.c16.raduna.storage.NeedDao;
import it.unisa.c16.raduna.storage.UtenteDao;
import it.unisa.c16.raduna.storage.ZonaCapDao;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class PubblicazioneNeedService {

    private static final Pattern NOME_PATTERN =
            Pattern.compile("^[A-Za-z]{2,}(?:\\s+[A-Za-z]+)*$");
    private static final Pattern INDIRIZZO_PATTERN = Pattern.compile(
            "^(?:[A-Za-zÀ-ÿ\\s]+\\s\\d+,\\s*)(\\d{5})\\s+[A-Za-zÀ-ÿ\\s]{2,}$");
    private static final List<String> GRAVITA_AMMESSE =
            List.of("bassa", "media", "alta");
    private static final List<String> COMPETENZE_AMMESSE = List.of(
            "Primo soccorso",
            "Mantenimento calma sotto stress",
            "Lavoro di squadra");
    private static final List<String> MEZZI_AMMESSI = List.of(
            "Automobili",
            "Camion",
            "Sacchi di sabbia",
            "Motopompe");
    private static final int NOME_MAX_LENGTH = 40;
    private static final int INDIRIZZO_MIN_LENGTH = 15;
    private static final int INDIRIZZO_MAX_LENGTH = 255;
    private static final int DESCRIZIONE_MAX_LENGTH = 256;

    private final UtenteDao utenteDao;
    private final EmergenzaDao emergenzaDao;
    private final NeedDao needDao;
    private final ZonaCapDao zonaCapDao;

    public PubblicazioneNeedService(
            final UtenteDao utenteDao,
            final EmergenzaDao emergenzaDao,
            final NeedDao needDao,
            final ZonaCapDao zonaCapDao) {
        this.utenteDao = utenteDao;
        this.emergenzaDao = emergenzaDao;
        this.needDao = needDao;
        this.zonaCapDao = zonaCapDao;
    }

    @Transactional(readOnly = true)
    public List<EmergenzaAttiva> emergenzeAttive(final String emailAmministratore) {
        verificaAmministratore(emailAmministratore);
        return List.copyOf(emergenzaDao.findActiveByAdminEmail(emailAmministratore));
    }

    public List<String> gravitaAmmesse() {
        return GRAVITA_AMMESSE;
    }

    public List<String> competenzeAmmesse() {
        return COMPETENZE_AMMESSE;
    }

    public List<String> mezziAmmessi() {
        return MEZZI_AMMESSI;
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

        String nome = normalizza(formData.nome());
        validaNome(nome);

        String indirizzo = normalizza(formData.indirizzoIntervento());
        String cap = validaIndirizzo(indirizzo);
        if (!zonaCapDao.existsByCap(cap)) {
            throw new PubblicazioneNeedException(
                    "indirizzoIntervento",
                    "Il CAP indicato non è presente nell'elenco dei CAP.");
        }

        String descrizione = normalizza(formData.descrizione());
        validaDescrizione(descrizione);

        String gravita = validaValore(
                formData.gravita(), GRAVITA_AMMESSE, "gravita",
                "Seleziona una gravità valida.");
        List<String> competenze = validaSelezione(
                formData.competenzeRichieste(),
                COMPETENZE_AMMESSE,
                "competenzeRichieste",
                true);
        List<String> mezzi = validaSelezione(
                formData.mezziRichiesti(),
                MEZZI_AMMESSI,
                "mezziRichiesti",
                false);
        int numeroVolontari = validaNumeroVolontari(formData.numeroVolontariRichiesti());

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
                nome,
                indirizzo,
                cap,
                descrizione,
                gravita,
                competenze,
                mezzi,
                numeroVolontari);
    }

    private void verificaAmministratore(final String emailAmministratore) {
        if (emailAmministratore == null
                || emailAmministratore.isBlank()
                || !utenteDao.existsPublicAdministratorByEmail(emailAmministratore)) {
            throw new AccessDeniedException(
                    "Solo un pubblico amministratore può pubblicare un Need.");
        }
    }

    private void validaNome(final String nome) {
        if (nome.length() > NOME_MAX_LENGTH || !NOME_PATTERN.matcher(nome).matches()) {
            throw new PubblicazioneNeedException(
                    "nome",
                    "Il nome deve contenere da 2 a 40 caratteri alfabetici e può includere spazi.");
        }
    }

    private String validaIndirizzo(final String indirizzo) {
        if (indirizzo.length() < INDIRIZZO_MIN_LENGTH
                || indirizzo.length() > INDIRIZZO_MAX_LENGTH) {
            throw new PubblicazioneNeedException(
                    "indirizzoIntervento",
                    "L'indirizzo deve contenere da 15 a 255 caratteri.");
        }
        Matcher matcher = INDIRIZZO_PATTERN.matcher(indirizzo);
        if (!matcher.matches()) {
            throw new PubblicazioneNeedException(
                    "indirizzoIntervento",
                    "Inserisci un indirizzo valido con via, numero civico e CAP.");
        }
        return matcher.group(1);
    }

    private void validaDescrizione(final String descrizione) {
        if (descrizione.isEmpty() || descrizione.length() > DESCRIZIONE_MAX_LENGTH) {
            throw new PubblicazioneNeedException(
                    "descrizione",
                    "La descrizione deve contenere da 1 a 256 caratteri.");
        }
    }

    private String validaValore(
            final String valore,
            final List<String> valoriAmmessi,
            final String campo,
            final String messaggio) {
        String normalizzato = normalizza(valore);
        return valoriAmmessi.stream()
                .filter(ammesso -> ammesso.equalsIgnoreCase(normalizzato))
                .findFirst()
                .orElseThrow(() -> new PubblicazioneNeedException(campo, messaggio));
    }

    private List<String> validaSelezione(
            final List<String> selezione,
            final List<String> valoriAmmessi,
            final String campo,
            final boolean obbligatoria) {
        if (selezione == null || selezione.isEmpty()) {
            if (obbligatoria) {
                throw new PubblicazioneNeedException(
                        campo, "Seleziona almeno una competenza.");
            }
            return List.of();
        }

        Set<String> valoriNormalizzati = new LinkedHashSet<>();
        for (String valore : selezione) {
            String canonico = validaValore(
                    valore,
                    valoriAmmessi,
                    campo,
                    "La selezione contiene un valore non ammesso.");
            valoriNormalizzati.add(canonico);
        }
        return List.copyOf(valoriNormalizzati);
    }

    private int validaNumeroVolontari(final String numeroVolontari) {
        String normalizzato = normalizza(numeroVolontari);
        if (!normalizzato.matches("([1-9]|[1-9][0-9]|100)")) {
            throw new PubblicazioneNeedException(
                    "numeroVolontariRichiesti",
                    "Il numero di volontari richiesti deve essere compreso tra 1 e 100.");
        }
        return Integer.parseInt(normalizzato);
    }

    private String normalizza(final String valore) {
        return valore == null ? "" : valore.strip();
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
