package it.unisa.c16.raduna.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.inOrder;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

import it.unisa.c16.raduna.model.EmergenzaAttiva;
import it.unisa.c16.raduna.service.PubblicazioneAvvisoService.AvvisoPubblicazioneFormData;
import it.unisa.c16.raduna.storage.AvvisoDao;
import it.unisa.c16.raduna.storage.EmergenzaDao;
import it.unisa.c16.raduna.storage.UtenteDao;
import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.mockito.InOrder;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.dao.DataAccessResourceFailureException;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.transaction.annotation.Transactional;

@ExtendWith(MockitoExtension.class)
class PubblicazioneAvvisoServiceTest {

    private static final long ID_EMERGENZA = 7L;
    private static final String EMAIL = "admin@example.invalid";
    private static final String M2 = "Seleziona un'emergenza attiva.";
    private static final String M3 =
            "L'emergenza selezionata non è attiva o non è gestita dal tuo ente.";
    private static final String M4 = "Il titolo deve contenere da 2 a 45 caratteri.";
    private static final String M5 = "Il testo deve contenere da 1 a 1000 caratteri.";

    @Mock
    private UtenteDao utenteDao;

    @Mock
    private EmergenzaDao emergenzaDao;

    @Mock
    private AvvisoDao avvisoDao;

    private PubblicazioneAvvisoService service() {
        return new PubblicazioneAvvisoService(utenteDao, emergenzaDao, avvisoDao);
    }

    @Test
    @DisplayName("TC_RFGSI2_19: emergenzeAttive restituisce l'elenco del DAO")
    void emergenzeAttiveRestituisceElencoDao() {
        final List<EmergenzaAttiva> emergenze =
                List.of(new EmergenzaAttiva(ID_EMERGENZA, "Emergenza di prova"));
        when(utenteDao.existsPublicAdministratorByEmail(EMAIL)).thenReturn(true);
        when(emergenzaDao.findActiveByAdminEmail(EMAIL)).thenReturn(emergenze);

        assertEquals(emergenze, service().emergenzeAttive(EMAIL));
        verify(emergenzaDao).findActiveByAdminEmail(EMAIL);
    }

    @ParameterizedTest
    @MethodSource("emailNonValide")
    @DisplayName("TC_RFGSI2_20: email non autorizzata blocca entrambi i metodi")
    void emailNonAutorizzataBloccaEntrambiIMetodi(final String email) {
        if (email != null && !email.isBlank()) {
            when(utenteDao.existsPublicAdministratorByEmail(email)).thenReturn(false);
        }

        final PubblicazioneAvvisoService service = service();
        assertThrows(AccessDeniedException.class, () -> service.emergenzeAttive(email));
        assertThrows(
                AccessDeniedException.class,
                () -> service.pubblica(email, form("7", "Titolo", "Testo")));

        verify(emergenzaDao, never()).findActiveByAdminEmail(email);
        verify(emergenzaDao, never())
                .findActiveByIdAndAdminEmailForUpdate(ID_EMERGENZA, email);
        verifyNoInteractions(avvisoDao);
    }

    @Test
    @DisplayName("TC_RFGSI2_21: pubblicazione valida blocca l'emergenza prima dell'inserimento")
    void pubblicazioneValidaBloccaPrimaDiInserire() {
        when(utenteDao.existsPublicAdministratorByEmail(EMAIL)).thenReturn(true);
        when(emergenzaDao.findActiveByIdAndAdminEmailForUpdate(ID_EMERGENZA, EMAIL))
                .thenReturn(Optional.of(new EmergenzaAttiva(ID_EMERGENZA, "Emergenza")));

        service().pubblica(EMAIL, form("7", "Avviso", "Testo"));

        final InOrder ordine = inOrder(emergenzaDao, avvisoDao);
        ordine.verify(emergenzaDao)
                .findActiveByIdAndAdminEmailForUpdate(ID_EMERGENZA, EMAIL);
        ordine.verify(avvisoDao).insert("Avviso", "Testo", ID_EMERGENZA);
    }

    @Test
    @DisplayName("TC_RFGSI2_22: spazi esterni di titolo e testo rimossi")
    void spaziEsterniSonoRimossiPrimaDelSalvataggio() {
        configuraEmergenzaValida();

        service().pubblica(EMAIL, form("7", "  Avviso  ", "  Testo  "));

        verify(avvisoDao).insert("Avviso", "Testo", ID_EMERGENZA);
    }

    @Test
    @DisplayName("TC_RFGSI2_23: terminatori normalizzati e a capo e accenti conservati")
    void terminatoriSonoNormalizzatiConservandoAccenti() {
        configuraEmergenzaValida();
        final String testo = "Città\r\nseconda riga\rterza\nquarta";

        service().pubblica(EMAIL, form("7", "Avviso", testo));

        verify(avvisoDao).insert("Avviso", "Città\nseconda riga\nterza\nquarta", ID_EMERGENZA);
    }

    @ParameterizedTest
    @MethodSource("titoliNonValidi")
    @DisplayName("TC_RFGSI2_24: titolo non valido produce M4 senza inserire")
    void titoloNonValidoProduceErrore(final String titolo) {
        configuraAmministratore();

        final PubblicazioneAvvisoException eccezione = assertThrows(
                PubblicazioneAvvisoException.class,
                () -> service().pubblica(EMAIL, form("7", titolo, "Testo")));

        assertEquals("titolo", eccezione.getCampo());
        assertEquals(M4, eccezione.getMessage());
        verifyNoInteractions(emergenzaDao, avvisoDao);
    }

    @ParameterizedTest
    @MethodSource("titoliValidi")
    @DisplayName("TC_RFGSI2_25: titolo ai limiti 2 e 45 caratteri accettato")
    void titoloAiLimitiAccettato(final String titolo) {
        configuraEmergenzaValida();

        service().pubblica(EMAIL, form("7", titolo, "Testo"));

        verify(avvisoDao).insert(titolo, "Testo", ID_EMERGENZA);
    }

    @ParameterizedTest
    @MethodSource("testiNonValidi")
    @DisplayName("TC_RFGSI2_26: testo non valido produce M5 senza inserire")
    void testoNonValidoProduceErrore(final String testo) {
        configuraAmministratore();

        final PubblicazioneAvvisoException eccezione = assertThrows(
                PubblicazioneAvvisoException.class,
                () -> service().pubblica(EMAIL, form("7", "Titolo", testo)));

        assertEquals("testo", eccezione.getCampo());
        assertEquals(M5, eccezione.getMessage());
        verifyNoInteractions(emergenzaDao, avvisoDao);
    }

    @ParameterizedTest
    @MethodSource("testiValidiAlLimite")
    @DisplayName("TC_RFGSI2_27: testo di 1 e 1000 caratteri accettato")
    void testoAiLimitiAccettato(final String testo) {
        configuraEmergenzaValida();

        service().pubblica(EMAIL, form("7", "Titolo", testo));

        verify(avvisoDao).insert("Titolo", testo, ID_EMERGENZA);
    }

    @Test
    @DisplayName("TC_RFGSI2_27: testo con CRLF supera il limite solo prima della normalizzazione")
    void testoConCrLfValutatoDopoNormalizzazione() {
        configuraEmergenzaValida();
        final String testo = "x\r\n".repeat(499) + "xx";

        service().pubblica(EMAIL, form("7", "Titolo", testo));

        verify(avvisoDao).insert("Titolo", "x\n".repeat(499) + "xx", ID_EMERGENZA);
    }

    @ParameterizedTest
    @MethodSource("identificativiVuoti")
    @DisplayName("TC_RFGSI2_28: identificativo vuoto produce M2")
    void identificativoVuotoProduceErrore(final String idEmergenza) {
        configuraAmministratore();

        final PubblicazioneAvvisoException eccezione = assertThrows(
                PubblicazioneAvvisoException.class,
                () -> service().pubblica(EMAIL, form(idEmergenza, "Titolo", "Testo")));

        assertEquals("idEmergenza", eccezione.getCampo());
        assertEquals(M2, eccezione.getMessage());
        verifyNoInteractions(emergenzaDao, avvisoDao);
    }

    @ParameterizedTest
    @MethodSource("identificativiNonValidi")
    @DisplayName("TC_RFGSI2_29: identificativo non numerico o fuori limite produce M3")
    void identificativoNonValidoProduceErrore(final String idEmergenza) {
        configuraAmministratore();

        final PubblicazioneAvvisoException eccezione = assertThrows(
                PubblicazioneAvvisoException.class,
                () -> service().pubblica(EMAIL, form(idEmergenza, "Titolo", "Testo")));

        assertEquals("idEmergenza", eccezione.getCampo());
        assertEquals(M3, eccezione.getMessage());
        verifyNoInteractions(emergenzaDao, avvisoDao);
    }

    @ParameterizedTest
    @MethodSource("idEmergenzaNonDisponibile")
    @DisplayName("TC_RFGSI2_30: emergenza non disponibile produce M3 senza inserire")
    void emergenzaNonDisponibileProduceErrore(final String idEmergenza) {
        configuraAmministratore();
        when(emergenzaDao.findActiveByIdAndAdminEmailForUpdate(ID_EMERGENZA, EMAIL))
                .thenReturn(Optional.empty());

        final PubblicazioneAvvisoException eccezione = assertThrows(
                PubblicazioneAvvisoException.class,
                () -> service().pubblica(EMAIL, form(idEmergenza, "Titolo", "Testo")));

        assertEquals("idEmergenza", eccezione.getCampo());
        assertEquals(M3, eccezione.getMessage());
        verify(avvisoDao, never()).insert("Titolo", "Testo", ID_EMERGENZA);
    }

    @ParameterizedTest
    @MethodSource("erroriDati")
    @DisplayName("TC_RFGSI2_31: DataAccessException da rilettura o inserimento propagata")
    void erroreAccessoDatiVienePropagato(final boolean erroreInLettura) {
        configuraAmministratore();
        final DataAccessResourceFailureException errore =
                new DataAccessResourceFailureException("errore dati");
        if (erroreInLettura) {
            when(emergenzaDao.findActiveByIdAndAdminEmailForUpdate(ID_EMERGENZA, EMAIL))
                    .thenThrow(errore);
        } else {
            when(emergenzaDao.findActiveByIdAndAdminEmailForUpdate(ID_EMERGENZA, EMAIL))
                    .thenReturn(Optional.of(
                            new EmergenzaAttiva(ID_EMERGENZA, "Emergenza di prova")));
            when(avvisoDao.insert("Titolo", "Testo", ID_EMERGENZA)).thenThrow(errore);
        }

        assertSame(
                errore,
                assertThrows(
                        DataAccessResourceFailureException.class,
                        () -> service().pubblica(EMAIL, form("7", "Titolo", "Testo"))));
    }

    @Test
    @DisplayName("TC_RFGSI2_32: annotazioni transazionali coerenti con le operazioni")
    void metodiHannoAnnotazioniTransazionaliCorrette() throws Exception {
        final Transactional annotazionePubblica = PubblicazioneAvvisoService.class
                .getMethod("pubblica", String.class, AvvisoPubblicazioneFormData.class)
                .getAnnotation(Transactional.class);
        final Transactional annotazioneElenco = PubblicazioneAvvisoService.class
                .getMethod("emergenzeAttive", String.class)
                .getAnnotation(Transactional.class);

        assertTrue(annotazionePubblica != null && !annotazionePubblica.readOnly());
        assertTrue(annotazioneElenco != null && annotazioneElenco.readOnly());
    }

    private void configuraAmministratore() {
        when(utenteDao.existsPublicAdministratorByEmail(EMAIL)).thenReturn(true);
    }

    private void configuraEmergenzaValida() {
        configuraAmministratore();
        when(emergenzaDao.findActiveByIdAndAdminEmailForUpdate(ID_EMERGENZA, EMAIL))
                .thenReturn(Optional.of(
                        new EmergenzaAttiva(ID_EMERGENZA, "Emergenza di prova")));
    }

    private AvvisoPubblicazioneFormData form(
            final String idEmergenza,
            final String titolo,
            final String testo) {
        return new AvvisoPubblicazioneFormData(idEmergenza, titolo, testo);
    }

    private static Stream<Arguments> emailNonValide() {
        return Stream.of(
                Arguments.of((String) null),
                Arguments.of(""),
                Arguments.of("   "),
                Arguments.of("non-admin@example.invalid"));
    }

    private static Stream<Arguments> titoliNonValidi() {
        return Stream.of(
                Arguments.of((String) null),
                Arguments.of(""),
                Arguments.of("   "),
                Arguments.of("A"),
                Arguments.of("A".repeat(46)));
    }

    private static Stream<Arguments> titoliValidi() {
        return Stream.of(Arguments.of("AB"), Arguments.of("A".repeat(45)));
    }

    private static Stream<Arguments> testiNonValidi() {
        return Stream.of(
                Arguments.of((String) null),
                Arguments.of(""),
                Arguments.of("   "),
                Arguments.of("\n\r\n"),
                Arguments.of("A".repeat(1001)));
    }

    private static Stream<Arguments> testiValidiAlLimite() {
        return Stream.of(Arguments.of("A"), Arguments.of("A".repeat(1000)));
    }

    private static Stream<Arguments> identificativiVuoti() {
        return Stream.of(
                Arguments.of((String) null),
                Arguments.of(""),
                Arguments.of("   "));
    }

    private static Stream<Arguments> identificativiNonValidi() {
        return Stream.of(
                Arguments.of("abc"),
                Arguments.of("0"),
                Arguments.of("-1"),
                Arguments.of("1.5"),
                Arguments.of("9223372036854775808"));
    }

    private static Stream<Arguments> idEmergenzaNonDisponibile() {
        return Stream.of(Arguments.of("7"));
    }

    private static Stream<Arguments> erroriDati() {
        return Stream.of(Arguments.of(true), Arguments.of(false));
    }
}
