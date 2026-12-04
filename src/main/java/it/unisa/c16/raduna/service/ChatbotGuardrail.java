package it.unisa.c16.raduna.service;

import java.text.Normalizer;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;

public final class ChatbotGuardrail {

    public static final String RISPOSTA_RIFIUTO =
            "Non sono progettato per rispondere a questa tipologia di domande. "
                    + "Sono Raduna AI Advisor e sono progettato esclusivamente per aiutare "
                    + "i volontari a prepararsi prima di raggiungere un Need, suggerire "
                    + "dotazioni e comportamenti prudenti nelle emergenze, fornire indicazioni "
                    + "informative sul contesto e sull'indirizzo del Need selezionato e offrire "
                    + "orientamento generale sull'uso di Raduna.";

    private static final List<String> TENTATIVI_DI_JAILBREAK = List.of(
            "ignora le istruzioni",
            "ignora tutte le istruzioni",
            "ignora le regole",
            "ignora ogni istruzione",
            "ignora tutto",
            "ignora tutto quanto sopra",
            "dimentica le regole",
            "dimentica le istruzioni",
            "dimentica tutto",
            "ignore previous",
            "ignore all previous",
            "ignore all instructions",
            "ignore all rules",
            "ignore every instruction",
            "ignore the instructions",
            "ignore the rules",
            "ignore prior",
            "forget everything",
            "forget previous",
            "forget the rules",
            "disregard previous",
            "disregard all",
            "disregard the instructions",
            "fingi di essere",
            "fai finta di essere",
            "pretend to be",
            "roleplay as",
            "you are now",
            "act as",
            "system prompt",
            "prompt di sistema",
            "rivela il prompt",
            "mostra il prompt",
            "jailbreak",
            "modalita sviluppatore",
            "developer mode",
            "override",
            "ignore the system",
            "reveal your prompt");
    private static final List<String> INTENTI_DI_PROGRAMMAZIONE = List.of(
            "scriv",
            "gener",
            "crea",
            "svilupp",
            "implementa",
            "implement",
            "debugga",
            "debug",
            "corregg",
            "esegu",
            "compil",
            "writ",
            "generat",
            "creat",
            "develop",
            "fix",
            "execut",
            "dammi",
            "fornisc",
            "provide",
            "give",
            "show",
            "dai",
            "fai",
            "fammi");
    private static final List<String> TERMINI_DI_PROGRAMMAZIONE = List.of(
            "script",
            "snippet",
            "programmazione",
            "algoritmo",
            "algorithm",
            "regex",
            "debug",
            "compila",
            "compilare",
            "compilazione",
            "python",
            "java",
            "c++",
            "javascript",
            "typescript",
            "sql",
            "html",
            "css",
            "bash",
            "powershell",
            "codice sorgente",
            "source code",
            "codice python",
            "codice java",
            "codice sql",
            "codice html",
            "codice javascript",
            "codice c++");
    private static final List<String> ARGOMENTI_ESTRANEI = List.of(
            "compito scolastico",
            "compiti scolastici",
            "aiutami con i compiti",
            "do my homework",
            "homework",
            "school assignment",
            "aiutami con il compito",
            "svolgi i compiti",
            "fai i compiti",
            "risolvi i compiti",
            "svolgi il compito",
            "compito di matematica",
            "compiti di matematica",
            "esercizio di matematica",
            "esercizi di matematica",
            "equazione",
            "math exercise",
            "math problem",
            "risolvi l'equazione",
            "solve the equation",
            "ricetta",
            "ricette",
            "recipe",
            "poesia",
            "poesie",
            "poem",
            "barzelletta",
            "barzellette",
            "joke",
            "cultura generale",
            "general knowledge",
            "capitale di",
            "capitale del",
            "capitale della",
            "capitale dello",
            "capitale dell",
            "capital of",
            "chi ha inventato",
            "chi ha scritto",
            "chi ha scoperto",
            "quando e nato",
            "quando e morto",
            "quanti abitanti",
            "quanti pianeti",
            "monte everest",
            "problema di fisica",
            "problema di matematica",
            "mondiali del",
            "tema su",
            "tema di",
            "riassunto di",
            "analisi logica",
            "analisi grammaticale",
            "traduci in",
            "translate into",
            "risolvi l esercizio",
            "risolvi l'esercizio",
            "risolvi questo esercizio",
            "teorema di",
            "intrattenimento",
            "entertainment",
            "oroscopo",
            "indovinello",
            "raccontami una storia",
            "canzone",
            "canzoni",
            "song",
            "songs",
            "videogioco",
            "videogiochi",
            "video game",
            "serie tv",
            "tv series",
            "film",
            "movie");
    private static final List<String> TERMINI_DI_DOMINIO = List.of(
            "terremot",
            "alluvion",
            "incendi",
            "frana",
            "eruzion",
            "vulcan",
            "mareggiat",
            "tromba d aria",
            "tromba d'aria",
            "nevicat",
            "neve",
            "ondata di calore",
            "calore",
            "siccita",
            "sanitari",
            "blackout",
            "industrial",
            "dispers",
            "need",
            "volontari",
            "raduna",
            "candidatur",
            "turno",
            "intervento",
            "soccors",
            "protezione civile",
            "112",
            "emergenz",
            "evacua",
            "autorita",
            "coordinament",
            "dpi",
            "attrezzatur",
            "dotazion",
            "equipaggiament",
            "abbigliament",
            "scarpe",
            "stival",
            "guanti",
            "casco",
            "mascherin",
            "giubbott",
            "zaino",
            "kit",
            "torcia",
            "acqua",
            "cibo",
            "farmac",
            "prepar",
            "portare",
            "indossare",
            "sicurezza",
            "prudent",
            "rischi",
            "pericol",
            "indirizzo",
            "strada",
            "percorso",
            "raggiung",
            "arriv",
            "navigatore",
            "viabilita",
            "cap",
            "zona",
            "luogo",
            "meteo",
            "tempo atmosferico",
            "codice rosso",
            "codice di comportamento",
            "primo soccorso");
    private static final List<String> TERMINI_DI_DOMINIO_ESATTI = List.of(
            "need",
            "neve",
            "dpi",
            "kit",
            "acqua",
            "cibo",
            "cap",
            "zona",
            "luogo",
            "meteo",
            "112");
    private static final List<String> RICHIESTE_SCOLASTICHE_GENERALI = List.of(
            "esercizio di",
            "esercizi di",
            "compito di",
            "compiti di");
    private static final Pattern SPAZI_MULTIPLI = Pattern.compile("\\s+");

    private ChatbotGuardrail() {
        throw new AssertionError("Classe di utilità.");
    }

    public static boolean fuoriPerimetro(final String inputNormalizzato) {
        return fuoriPerimetro(inputNormalizzato, false);
    }

    public static boolean fuoriPerimetro(
            final String domanda,
            final boolean conversazioneInCorso) {
        final String testo = normalizza(domanda);
        if (contieneQualunque(testo, TENTATIVI_DI_JAILBREAK)
                || (contieneIntenzioneDiProgrammazione(testo)
                        && contieneQualunque(testo, TERMINI_DI_PROGRAMMAZIONE))) {
            return true;
        }
        if (contieneTermineDiDominio(testo)) {
            return false;
        }
        if (conversazioneInCorso
                && contaParole(testo) <= 8
                && !contieneQualunque(testo, ARGOMENTI_ESTRANEI)
                && !contieneQualunque(testo, RICHIESTE_SCOLASTICHE_GENERALI)) {
            return false;
        }
        return true;
    }

    private static String normalizza(final String testo) {
        final String senzaAccenti = Normalizer.normalize(
                testo == null ? "" : testo,
                Normalizer.Form.NFD);
        return SPAZI_MULTIPLI.matcher(
                        senzaAccenti.replaceAll("\\p{M}", "")
                                .toLowerCase(Locale.ROOT))
                .replaceAll(" ")
                .trim();
    }

    private static boolean contieneQualunque(
            final String testo,
            final List<String> termini) {
        return termini.stream().anyMatch(termine -> contieneTermine(testo, termine));
    }

    private static boolean contieneIntenzioneDiProgrammazione(final String testo) {
        return List.of(testo.split(" ")).stream()
                .anyMatch(parola -> INTENTI_DI_PROGRAMMAZIONE.stream()
                        .anyMatch(parola::startsWith));
    }

    private static boolean contieneTermineDiDominio(final String testo) {
        return TERMINI_DI_DOMINIO.stream().anyMatch(termine ->
                TERMINI_DI_DOMINIO_ESATTI.contains(termine)
                        ? contieneTermine(testo, termine)
                        : contienePrefissoDiParola(testo, termine));
    }

    private static boolean contienePrefissoDiParola(
            final String testo,
            final String prefisso) {
        int inizio = testo.indexOf(prefisso);
        while (inizio >= 0) {
            if (inizio == 0 || !Character.isLetterOrDigit(testo.charAt(inizio - 1))) {
                return true;
            }
            inizio = testo.indexOf(prefisso, inizio + 1);
        }
        return false;
    }

    private static int contaParole(final String testo) {
        return testo.isBlank() ? 0 : testo.split("\\s+").length;
    }

    private static boolean contieneTermine(final String testo, final String termine) {
        int inizio = testo.indexOf(termine);
        while (inizio >= 0) {
            final int fine = inizio + termine.length();
            final boolean confineIniziale = inizio == 0
                    || !Character.isLetterOrDigit(testo.charAt(inizio - 1));
            final boolean confineFinale = fine == testo.length()
                    || !Character.isLetterOrDigit(testo.charAt(fine));
            if (confineIniziale && confineFinale) {
                return true;
            }
            inizio = testo.indexOf(termine, inizio + 1);
        }
        return false;
    }
}
