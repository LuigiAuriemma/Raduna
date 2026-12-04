package it.unisa.c16.raduna.service;

import it.unisa.c16.raduna.model.DatiNeedValidi;
import it.unisa.c16.raduna.storage.ZonaCapDao;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.springframework.stereotype.Component;

@Component
public class ValidazioneDatiNeed {

    private static final Pattern NOME_PATTERN = Pattern.compile("^[A-Za-z ]{2,40}$");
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
    private static final int INDIRIZZO_MIN_LENGTH = 15;
    private static final int INDIRIZZO_MAX_LENGTH = 255;
    private static final int DESCRIZIONE_MAX_LENGTH = 256;

    private final ZonaCapDao zonaCapDao;

    public ValidazioneDatiNeed(final ZonaCapDao zonaCapDao) {
        this.zonaCapDao = zonaCapDao;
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

    public DatiNeedValidi valida(
            final String nome,
            final String indirizzoIntervento,
            final String descrizione,
            final String gravita,
            final List<String> competenzeRichieste,
            final List<String> mezziRichiesti,
            final String numeroVolontariRichiesti) {
        String nomeNormalizzato = normalizza(nome);
        if (!NOME_PATTERN.matcher(nomeNormalizzato).matches()) {
            throw new DatiNeedNonValidiException(
                    "nome",
                    "Il nome deve contenere da 2 a 40 caratteri alfabetici e può includere spazi.");
        }

        String indirizzoNormalizzato = normalizza(indirizzoIntervento);
        String cap = validaIndirizzo(indirizzoNormalizzato);
        if (!zonaCapDao.existsByCap(cap)) {
            throw new DatiNeedNonValidiException(
                    "indirizzoIntervento",
                    "Il CAP indicato non è presente nell'elenco dei CAP.");
        }

        String descrizioneNormalizzata = normalizza(descrizione);
        if (descrizioneNormalizzata.isEmpty()
                || descrizioneNormalizzata.length() > DESCRIZIONE_MAX_LENGTH) {
            throw new DatiNeedNonValidiException(
                    "descrizione",
                    "La descrizione deve contenere da 1 a 256 caratteri.");
        }

        String gravitaNormalizzata = validaValore(
                gravita, GRAVITA_AMMESSE, "gravita",
                "Seleziona una gravità valida.");
        List<String> competenze = validaSelezione(
                competenzeRichieste,
                COMPETENZE_AMMESSE,
                "competenzeRichieste",
                true);
        List<String> mezzi = validaSelezione(
                mezziRichiesti,
                MEZZI_AMMESSI,
                "mezziRichiesti",
                false);
        int numeroVolontari = validaNumeroVolontari(numeroVolontariRichiesti);

        return new DatiNeedValidi(
                nomeNormalizzato,
                indirizzoNormalizzato,
                cap,
                descrizioneNormalizzata,
                gravitaNormalizzata,
                competenze,
                mezzi,
                numeroVolontari);
    }

    private String validaIndirizzo(final String indirizzo) {
        if (indirizzo.length() < INDIRIZZO_MIN_LENGTH
                || indirizzo.length() > INDIRIZZO_MAX_LENGTH) {
            throw new DatiNeedNonValidiException(
                    "indirizzoIntervento",
                    "L'indirizzo deve contenere da 15 a 255 caratteri.");
        }
        Matcher matcher = INDIRIZZO_PATTERN.matcher(indirizzo);
        if (!matcher.matches()) {
            throw new DatiNeedNonValidiException(
                    "indirizzoIntervento",
                    "Inserisci un indirizzo valido con via, numero civico e CAP.");
        }
        return matcher.group(1);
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
                .orElseThrow(() -> new DatiNeedNonValidiException(campo, messaggio));
    }

    private List<String> validaSelezione(
            final List<String> selezione,
            final List<String> valoriAmmessi,
            final String campo,
            final boolean obbligatoria) {
        if (selezione == null || selezione.isEmpty()) {
            if (obbligatoria) {
                throw new DatiNeedNonValidiException(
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
            throw new DatiNeedNonValidiException(
                    "numeroVolontariRichiesti",
                    "Il numero di volontari richiesti deve essere compreso tra 1 e 100.");
        }
        return Integer.parseInt(normalizzato);
    }

    private String normalizza(final String valore) {
        return valore == null ? "" : valore.strip();
    }
}
