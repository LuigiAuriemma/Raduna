package it.unisa.c16.raduna.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.lenient;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import it.unisa.c16.raduna.model.NeedDaModificare;
import it.unisa.c16.raduna.service.ModificaNeedService.NeedModificaFormData;
import it.unisa.c16.raduna.storage.NeedDao;
import it.unisa.c16.raduna.storage.UtenteDao;
import it.unisa.c16.raduna.storage.ZonaCapDao;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.dao.DataAccessException;
import org.springframework.dao.DataAccessResourceFailureException;

@ExtendWith(MockitoExtension.class)
class ModificaNeedServiceTest {

    private static final long NEED_ID = 191L;
    private static final String ADMIN_EMAIL = "amministratore@example.invalid";
    private static final String NOME_ORIGINALE = "Sgombero fango via Ravegnana";
    private static final String NOME_EMERGENZA = "Allagamento zona Sud";
    private static final String INDIRIZZO_ORIGINALE = "Via Ravegnana 12, 48018 Faenza";
    private static final String DESCRIZIONE_ORIGINALE =
            "Intervento di sgombero del fango.";
    private static final List<String> COMPETENZE_ORIGINALI =
            List.of("Primo soccorso");
    private static final List<String> MEZZI_ORIGINALI = List.of("Motopompe");

    @Mock
    private NeedDao needDao;

    @Mock
    private UtenteDao utenteDao;

    @Mock
    private ZonaCapDao zonaCapDao;

    private ModificaNeedService service;

    @BeforeEach
    void setUp() {
        service = new ModificaNeedService(
                needDao,
                utenteDao,
                new ValidazioneDatiNeed(zonaCapDao));
        lenient().when(utenteDao.existsPublicAdministratorByEmail(ADMIN_EMAIL))
                .thenReturn(true);
        lenient().when(zonaCapDao.existsByCap(anyString())).thenReturn(true);
    }

    @Test
    @DisplayName("TC_GN3_2: il nome di un carattere viene rifiutato")
    void tcGn3Id2RifiutaNomeTroppoBreve() {
        assertValidationFailure(
                "nome",
                form("S", INDIRIZZO_ORIGINALE, DESCRIZIONE_ORIGINALE,
                        "media", COMPETENZE_ORIGINALI, MEZZI_ORIGINALI, "10"),
                10,
                10,
                "coperto");
    }

    @Test
    @DisplayName("TC_GN3_3: il nome di 61 caratteri viene rifiutato sul campo nome")
    void tcGn3Id3RifiutaNomeLungoSulCampoNome() {
        assertValidationFailure(
                "nome",
                form(
                        "Sgombero fango e messa in sicurezza argini via Ravegnana Nord",
                        INDIRIZZO_ORIGINALE,
                        DESCRIZIONE_ORIGINALE,
                        "media",
                        COMPETENZE_ORIGINALI,
                        MEZZI_ORIGINALI,
                        "10"),
                10,
                10,
                "coperto");
    }

    @Test
    @DisplayName("TC_GN3_4: il formato del nome viene rifiutato")
    void tcGn3Id4RifiutaNomeConCaratteriNonAmmessi() {
        assertValidationFailure(
                "nome",
                form("Sgombero fango 2", INDIRIZZO_ORIGINALE,
                        DESCRIZIONE_ORIGINALE, "media", COMPETENZE_ORIGINALI,
                        MEZZI_ORIGINALI, "10"),
                10,
                10,
                "coperto");
    }

    @Test
    @DisplayName("TC_GN3_5: l'indirizzo troppo corto viene rifiutato")
    void tcGn3Id5RifiutaIndirizzoTroppoCorto() {
        assertValidationFailure(
                "indirizzoIntervento",
                form(NOME_ORIGINALE, "Via Roma 1", DESCRIZIONE_ORIGINALE,
                        "media", COMPETENZE_ORIGINALI, MEZZI_ORIGINALI, "10"),
                10,
                10,
                "coperto");
    }

    @Test
    @DisplayName("TC_GN3_6: l'indirizzo troppo lungo viene rifiutato")
    void tcGn3Id6RifiutaIndirizzoTroppoLungo() {
        final String indirizzoLungo =
                "Via Ravegnana 12, 48018 Faenza " + "Zona industriale ".repeat(20);
        assertValidationFailure(
                "indirizzoIntervento",
                form(NOME_ORIGINALE, indirizzoLungo, DESCRIZIONE_ORIGINALE,
                        "media", COMPETENZE_ORIGINALI, MEZZI_ORIGINALI, "10"),
                10,
                10,
                "coperto");
    }

    @Test
    @DisplayName("TC_GN3_7: il formato dell'indirizzo viene rifiutato")
    void tcGn3Id7RifiutaIndirizzoSenzaNumeroCivico() {
        assertValidationFailure(
                "indirizzoIntervento",
                form(NOME_ORIGINALE, "Via Ravegnana, 48018 Faenza",
                        DESCRIZIONE_ORIGINALE, "media", COMPETENZE_ORIGINALI,
                        MEZZI_ORIGINALI, "10"),
                10,
                10,
                "coperto");
    }

    @Test
    @DisplayName("TC_GN3_8: il CAP con lunghezza errata viene rifiutato")
    void tcGn3Id8RifiutaCapConLunghezzaErrata() {
        assertValidationFailure(
                "indirizzoIntervento",
                form(NOME_ORIGINALE, "Via Ravegnana 12, 480 Faenza",
                        DESCRIZIONE_ORIGINALE, "media", COMPETENZE_ORIGINALI,
                        MEZZI_ORIGINALI, "10"),
                10,
                10,
                "coperto");
    }

    @Test
    @DisplayName("TC_GN3_9: la descrizione vuota viene rifiutata")
    void tcGn3Id9RifiutaDescrizioneVuota() {
        assertValidationFailure(
                "descrizione",
                form(NOME_ORIGINALE, INDIRIZZO_ORIGINALE, "",
                        "media", COMPETENZE_ORIGINALI, MEZZI_ORIGINALI, "10"),
                10,
                10,
                "coperto");
    }

    @Test
    @DisplayName("TC_GN3_10: la descrizione oltre 256 caratteri viene rifiutata")
    void tcGn3Id10RifiutaDescrizioneTroppoLunga() {
        final String descrizioneLunga = "Intervento urgente di sgombero. ".repeat(10);
        assertValidationFailure(
                "descrizione",
                form(NOME_ORIGINALE, INDIRIZZO_ORIGINALE, descrizioneLunga,
                        "media", COMPETENZE_ORIGINALI, MEZZI_ORIGINALI, "10"),
                10,
                10,
                "coperto");
    }

    @Test
    @DisplayName("TC_GN3_11: la gravità vuota viene rifiutata")
    void tcGn3Id11RifiutaGravitaVuota() {
        assertValidationFailure(
                "gravita",
                form(NOME_ORIGINALE, INDIRIZZO_ORIGINALE,
                        DESCRIZIONE_ORIGINALE, "", COMPETENZE_ORIGINALI,
                        MEZZI_ORIGINALI, "10"),
                10,
                10,
                "coperto");
    }

    @Test
    @DisplayName("TC_GN3_12: una gravità non ammessa viene rifiutata")
    void tcGn3Id12RifiutaGravitaNonAmmessa() {
        assertValidationFailure(
                "gravita",
                form(NOME_ORIGINALE, INDIRIZZO_ORIGINALE,
                        DESCRIZIONE_ORIGINALE, "gravissima",
                        COMPETENZE_ORIGINALI, MEZZI_ORIGINALI, "10"),
                10,
                10,
                "coperto");
    }

    @Test
    @DisplayName("TC_GN3_13: l'assenza di competenze richieste viene rifiutata")
    void tcGn3Id13RifiutaCompetenzeVuote() {
        assertValidationFailure(
                "competenzeRichieste",
                form(NOME_ORIGINALE, INDIRIZZO_ORIGINALE,
                        DESCRIZIONE_ORIGINALE, "media", List.of(),
                        MEZZI_ORIGINALI, "10"),
                10,
                10,
                "coperto");
    }

    @Test
    @DisplayName("TC_GN3_14: una competenza non ammessa viene rifiutata")
    void tcGn3Id14RifiutaCompetenzaNonAmmessa() {
        assertValidationFailure(
                "competenzeRichieste",
                form(NOME_ORIGINALE, INDIRIZZO_ORIGINALE,
                        DESCRIZIONE_ORIGINALE, "media",
                        List.of("Primo soccorso", "Bravura ai videogiochi"),
                        MEZZI_ORIGINALI, "10"),
                10,
                10,
                "coperto");
    }

    @Test
    @DisplayName("TC_GN3_15: la modifica senza mezzi conserva copertura e stato aperto")
    void tcGn3Id15ModificaSenzaMezziConStatoAperto() {
        stubNeed(10, 15, "aperto");
        final NeedModificaFormData dati = form(
                NOME_ORIGINALE,
                INDIRIZZO_ORIGINALE,
                DESCRIZIONE_ORIGINALE,
                "media",
                COMPETENZE_ORIGINALI,
                List.of(),
                "15");

        service.conferma(NEED_ID, ADMIN_EMAIL, dati);

        verify(needDao).updateNeedForAdmin(
                NEED_ID,
                ADMIN_EMAIL,
                NOME_ORIGINALE,
                INDIRIZZO_ORIGINALE,
                "48018",
                DESCRIZIONE_ORIGINALE,
                "media",
                15,
                "aperto");
        verify(needDao).replaceRequiredCompetenciesAndMeans(
                NEED_ID, COMPETENZE_ORIGINALI, List.of());
    }

    @Test
    @DisplayName("TC_GN3_16: un mezzo non ammesso viene rifiutato")
    void tcGn3Id16RifiutaMezzoNonAmmesso() {
        assertValidationFailure(
                "mezziRichiesti",
                form(NOME_ORIGINALE, INDIRIZZO_ORIGINALE,
                        DESCRIZIONE_ORIGINALE, "media",
                        COMPETENZE_ORIGINALI,
                        List.of("Motopompe", "Jet privato"), "10"),
                10,
                10,
                "coperto");
    }

    @Test
    @DisplayName("TC_GN3_17: il numero volontari non numerico viene rifiutato")
    void tcGn3Id17RifiutaNumeroVolontariNonNumerico() {
        assertValidationFailure(
                "numeroVolontariRichiesti",
                form(NOME_ORIGINALE, INDIRIZZO_ORIGINALE,
                        DESCRIZIONE_ORIGINALE, "media",
                        COMPETENZE_ORIGINALI, MEZZI_ORIGINALI, "venti"),
                10,
                10,
                "coperto");
    }

    @Test
    @DisplayName("TC_GN3_18: zero volontari richiesti viene rifiutato")
    void tcGn3Id18RifiutaNumeroVolontariZero() {
        assertValidationFailure(
                "numeroVolontariRichiesti",
                form(NOME_ORIGINALE, INDIRIZZO_ORIGINALE,
                        DESCRIZIONE_ORIGINALE, "media",
                        COMPETENZE_ORIGINALI, MEZZI_ORIGINALI, "0"),
                0,
                10,
                "aperto");
    }

    @Test
    @DisplayName("TC_GN3_19: più di 100 volontari richiesti viene rifiutato")
    void tcGn3Id19RifiutaNumeroVolontariOltreMassimo() {
        assertValidationFailure(
                "numeroVolontariRichiesti",
                form(NOME_ORIGINALE, INDIRIZZO_ORIGINALE,
                        DESCRIZIONE_ORIGINALE, "media",
                        COMPETENZE_ORIGINALI, MEZZI_ORIGINALI, "101"),
                10,
                10,
                "coperto");
    }

    @Test
    @DisplayName("TC_GN3_20: meno volontari degli assegnati viene rifiutato")
    void tcGn3Id20RifiutaNumeroInferioreAgliAssegnati() {
        assertValidationFailure(
                "numeroVolontariRichiesti",
                form(NOME_ORIGINALE, INDIRIZZO_ORIGINALE,
                        DESCRIZIONE_ORIGINALE, "media",
                        COMPETENZE_ORIGINALI, MEZZI_ORIGINALI, "5"),
                10,
                10,
                "coperto");
    }

    @Test
    @DisplayName("TC_GN3_22: un errore tecnico impedisce il salvataggio")
    void tcGn3Id22SegnalaFallimentoDelSalvataggio() {
        stubNeed(10, 10, "coperto");
        final NeedModificaFormData dati = form(
                NOME_ORIGINALE,
                INDIRIZZO_ORIGINALE,
                DESCRIZIONE_ORIGINALE,
                "media",
                COMPETENZE_ORIGINALI,
                MEZZI_ORIGINALI,
                "20");
        doThrow(new DataAccessResourceFailureException("Errore di connessione"))
                .when(needDao)
                .updateNeedForAdmin(
                        NEED_ID,
                        ADMIN_EMAIL,
                        NOME_ORIGINALE,
                        INDIRIZZO_ORIGINALE,
                        "48018",
                        DESCRIZIONE_ORIGINALE,
                        "media",
                        20,
                        "aperto");

        assertThrows(
                DataAccessException.class,
                () -> service.conferma(NEED_ID, ADMIN_EMAIL, dati));

        verify(needDao).updateNeedForAdmin(
                NEED_ID,
                ADMIN_EMAIL,
                NOME_ORIGINALE,
                INDIRIZZO_ORIGINALE,
                "48018",
                DESCRIZIONE_ORIGINALE,
                "media",
                20,
                "aperto");
        verify(needDao, never()).replaceRequiredCompetenciesAndMeans(
                NEED_ID, COMPETENZE_ORIGINALI, MEZZI_ORIGINALI);
    }

    @Test
    @DisplayName("TC_GN3_23: tutti i campi vengono aggiornati con zero assegnati")
    void tcGn3Id23ModificaCompletaSenzaAssegnati() {
        stubNeed(0, 10, "aperto");
        final NeedModificaFormData dati = form(
                "Messa in sicurezza argine Lamone",
                "Via Argine 4, 48018 Faenza",
                "Rinforzo argine e presidio con motopompe.",
                "Alta",
                List.of("Primo soccorso"),
                List.of("Motopompe"),
                "15");

        service.conferma(NEED_ID, ADMIN_EMAIL, dati);

        verify(needDao).updateNeedForAdmin(
                NEED_ID,
                ADMIN_EMAIL,
                "Messa in sicurezza argine Lamone",
                "Via Argine 4, 48018 Faenza",
                "48018",
                "Rinforzo argine e presidio con motopompe.",
                "alta",
                15,
                "aperto");
        verify(needDao).replaceRequiredCompetenciesAndMeans(
                NEED_ID, List.of("Primo soccorso"), List.of("Motopompe"));
    }

    @Test
    @DisplayName("TC_GN3_24: richiesti uguali agli assegnati rendono il Need coperto")
    void tcGn3Id24AggiornaStatoApertoACoperto() {
        stubNeed(10, 15, "aperto");
        final NeedModificaFormData dati = form(
                NOME_ORIGINALE,
                INDIRIZZO_ORIGINALE,
                DESCRIZIONE_ORIGINALE,
                "media",
                COMPETENZE_ORIGINALI,
                MEZZI_ORIGINALI,
                "10");

        service.conferma(NEED_ID, ADMIN_EMAIL, dati);

        verify(needDao).updateNeedForAdmin(
                NEED_ID,
                ADMIN_EMAIL,
                NOME_ORIGINALE,
                INDIRIZZO_ORIGINALE,
                "48018",
                DESCRIZIONE_ORIGINALE,
                "media",
                10,
                "coperto");
    }

    @Test
    @DisplayName("TC_GN3_25: mezzi e competenze multipli aggiornano la copertura")
    void tcGn3Id25ModificaConMezziECompetenzeMultipli() {
        stubNeed(10, 10, "coperto");
        final List<String> competenze =
                List.of("Primo soccorso", "Lavoro di squadra");
        final List<String> mezzi = List.of("Sacchi di sabbia", "Motopompe");
        final NeedModificaFormData dati = form(
                NOME_ORIGINALE,
                INDIRIZZO_ORIGINALE,
                DESCRIZIONE_ORIGINALE,
                "media",
                competenze,
                mezzi,
                "20");

        service.conferma(NEED_ID, ADMIN_EMAIL, dati);

        verify(needDao).updateNeedForAdmin(
                NEED_ID,
                ADMIN_EMAIL,
                NOME_ORIGINALE,
                INDIRIZZO_ORIGINALE,
                "48018",
                DESCRIZIONE_ORIGINALE,
                "media",
                20,
                "aperto");
        verify(needDao).replaceRequiredCompetenciesAndMeans(
                NEED_ID, competenze, mezzi);
    }

    @Test
    @DisplayName("TC_GN3_26: un CAP non presente nell'elenco viene rifiutato")
    void tcGn3Id26RifiutaCapNonPresente() {
        when(zonaCapDao.existsByCap("00000")).thenReturn(false);
        assertValidationFailure(
                "indirizzoIntervento",
                form(NOME_ORIGINALE, "Via Ravegnana 12, 00000 Faenza",
                        DESCRIZIONE_ORIGINALE, "media",
                        COMPETENZE_ORIGINALI, MEZZI_ORIGINALI, "15"),
                10,
                15,
                "aperto");
    }

    private void assertValidationFailure(
            final String campo,
            final NeedModificaFormData dati,
            final int assegnati,
            final int richiesti,
            final String stato) {
        stubNeed(assegnati, richiesti, stato);

        final ModificaNeedException exception = assertThrows(
                ModificaNeedException.class,
                () -> service.prepara(NEED_ID, ADMIN_EMAIL, dati));

        assertEquals(campo, exception.getCampo());
        verify(needDao, never()).updateNeedForAdmin(
                anyLong(),
                anyString(),
                anyString(),
                anyString(),
                anyString(),
                anyString(),
                anyString(),
                anyInt(),
                anyString());
    }

    private void stubNeed(
            final int assegnati,
            final int richiesti,
            final String stato) {
        final NeedDaModificare need = new NeedDaModificare(
                NEED_ID,
                NOME_EMERGENZA,
                NOME_ORIGINALE,
                INDIRIZZO_ORIGINALE,
                "48018",
                DESCRIZIONE_ORIGINALE,
                "media",
                COMPETENZE_ORIGINALI,
                MEZZI_ORIGINALI,
                richiesti,
                assegnati,
                stato);
        lenient().when(needDao.findNeedForModification(NEED_ID, ADMIN_EMAIL))
                .thenReturn(Optional.of(need));
        lenient().when(needDao.findNeedForModificationForUpdate(NEED_ID, ADMIN_EMAIL))
                .thenReturn(Optional.of(need));
    }

    private NeedModificaFormData form(
            final String nome,
            final String indirizzo,
            final String descrizione,
            final String gravita,
            final List<String> competenze,
            final List<String> mezzi,
            final String numeroVolontari) {
        return new NeedModificaFormData(
                nome,
                indirizzo,
                descrizione,
                gravita,
                competenze,
                mezzi,
                numeroVolontari);
    }
}
