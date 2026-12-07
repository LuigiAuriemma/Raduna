package it.unisa.c16.raduna.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

import it.unisa.c16.raduna.model.Candidatura;
import it.unisa.c16.raduna.model.Need;
import it.unisa.c16.raduna.model.NeedPubblicato;
import it.unisa.c16.raduna.storage.CandidaturaDAO;
import it.unisa.c16.raduna.storage.CategoriaDao;
import it.unisa.c16.raduna.storage.NeedDao;
import it.unisa.c16.raduna.storage.UtenteDao;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicReference;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class ChiusuraNeedServiceTest {

    private static final long ID_NEED = 10L;
    private static final String EMAIL_AMMINISTRATORE = "admin@example.invalid";
    private static final LocalDateTime CHECK_IN =
            LocalDateTime.of(2026, 12, 3, 10, 0);
    private static final LocalDateTime CHECK_OUT =
            LocalDateTime.of(2026, 12, 3, 11, 0);

    @Mock
    private NeedDao needDao;

    @Mock
    private UtenteDao utenteDao;

    @Mock
    private VerificaCheckOutNeed verificaCheckOutNeed;

    @Mock
    private CandidaturaDAO candidaturaDao;

    @Mock
    private CategoriaDao categoriaDao;

    private ChiusuraNeedService service;
    private AtomicReference<Need> needNotificato;

    @BeforeEach
    void setUp() {
        needNotificato = new AtomicReference<>();
        final NotificaChiusuraNeed observer = needNotificato::set;
        service = new ChiusuraNeedService(
                needDao,
                utenteDao,
                verificaCheckOutNeed,
                List.of(new ScoreboardService(candidaturaDao, categoriaDao), observer));
    }

    @Test
    @DisplayName("TC_GN6_1: blocca la chiusura se un partecipante non ha il check-out")
    void bloccaChiusuraConPartecipanteSenzaCheckOut() {
        configuraNeed("Bassa");
        final Candidatura partecipanteSenzaCheckout = candidatura(
                2L,
                "senza-checkout@example.invalid",
                CHECK_IN,
                null);
        when(verificaCheckOutNeed.verificaCheckOutNeed(ID_NEED))
                .thenReturn(new EsitoVerificaCheckOutNeed(
                        List.of(
                                candidatura(
                                        1L,
                                        "completato@example.invalid",
                                        CHECK_IN,
                                        CHECK_OUT),
                                partecipanteSenzaCheckout),
                        List.of("senza-checkout@example.invalid"),
                        false,
                        List.of(partecipanteSenzaCheckout)));

        final ChiusuraNeedException exception = assertThrows(
                ChiusuraNeedException.class,
                () -> service.chiudiNeed(ID_NEED, EMAIL_AMMINISTRATORE));

        assertEquals(
                List.of("senza-checkout@example.invalid"),
                exception.getVolontariSenzaCheckout());
        verify(needDao, never()).closeNeed(ID_NEED, EMAIL_AMMINISTRATORE);
        verifyNoInteractions(candidaturaDao);
        assertNull(needNotificato.get());
    }

    @Test
    @DisplayName("TC_GN6_2: annullare la conferma impedisce l'invio della chiusura")
    void annullamentoConfermaImpedisceInvioChiusura() throws IOException {
        final String confermaChiusura = "onsubmit=\"return confirm("
                + "'Confermi la chiusura del Need?');\"";
        final InputStream templateStream =
                getClass().getResourceAsStream("/templates/need-pubblicati.html");
        assertNotNull(templateStream);

        final String template;
        try (templateStream) {
            template = new String(
                    templateStream.readAllBytes(),
                    StandardCharsets.UTF_8);
        }

        assertTrue(template.contains(confermaChiusura));
    }

    @Test
    @DisplayName("TC_GN6_3: un errore tecnico non notifica la chiusura")
    void erroreTecnicoMantieneNeedAperto() {
        configuraNeed("Bassa");
        configuraPartecipantiCompleti();
        doThrow(new IllegalStateException("Errore di persistenza"))
                .when(needDao)
                .closeNeed(ID_NEED, EMAIL_AMMINISTRATORE);

        assertThrows(
                IllegalStateException.class,
                () -> service.chiudiNeed(ID_NEED, EMAIL_AMMINISTRATORE));

        verifyNoInteractions(candidaturaDao);
        assertNull(needNotificato.get());
    }

    @Test
    @DisplayName("TC_GN6_4: una gravita inattesa interrompe la chiusura")
    void gravitaInattesaInterrompeChiusura() {
        configuraNeed("Inattesa");
        configuraPartecipantiCompleti();
        when(needDao.closeNeed(ID_NEED, EMAIL_AMMINISTRATORE)).thenReturn(1);

        // L'eccezione deve uscire dal metodo transazionale per causare il rollback.
        final GravitaInattesaException exception = assertThrows(
                GravitaInattesaException.class,
                () -> service.chiudiNeed(ID_NEED, EMAIL_AMMINISTRATORE));

        assertTrue(exception.getMessage().startsWith("Gravità del Need non valida"));
        verifyNoInteractions(candidaturaDao);
        assertNull(needNotificato.get());
    }

    @Test
    @DisplayName("TC_GN6_5: chiude il Need e assegna 10 punti per gravita bassa")
    void gravitaBassaAssegnaDieciPunti() {
        verificaChiusuraEAssegnazionePunti("Bassa", 10);
    }

    @Test
    @DisplayName("TC_GN6_6: chiude il Need e assegna 20 punti per gravita media")
    void gravitaMediaAssegnaVentiPunti() {
        verificaChiusuraEAssegnazionePunti("Media", 20);
    }

    @Test
    @DisplayName("TC_GN6_7: chiude il Need e assegna 30 punti per gravita alta")
    void gravitaAltaAssegnaTrentaPunti() {
        verificaChiusuraEAssegnazionePunti("Alta", 30);
    }

    private void verificaChiusuraEAssegnazionePunti(
            final String gravita,
            final int puntiAttesi) {
        configuraNeed(gravita);
        configuraPartecipantiCompleti();
        when(needDao.closeNeed(ID_NEED, EMAIL_AMMINISTRATORE)).thenReturn(1);
        when(candidaturaDao.aggiornaPuntiOttenuti(1L, puntiAttesi)).thenReturn(1);
        when(candidaturaDao.aggiornaPuntiOttenuti(2L, puntiAttesi)).thenReturn(1);

        service.chiudiNeed(ID_NEED, EMAIL_AMMINISTRATORE);

        verify(needDao).closeNeed(ID_NEED, EMAIL_AMMINISTRATORE);
        final Need needChiuso = needNotificato.get();
        assertNotNull(needChiuso);
        assertEquals("chiuso", needChiuso.stato());
        verify(candidaturaDao).aggiornaPuntiOttenuti(1L, puntiAttesi);
        verify(candidaturaDao).aggiornaPuntiOttenuti(2L, puntiAttesi);
    }

    private void configuraNeed(final String gravita) {
        when(utenteDao.existsPublicAdministratorByEmail(EMAIL_AMMINISTRATORE))
                .thenReturn(true);
        when(needDao.findPublishedForClosure(ID_NEED, EMAIL_AMMINISTRATORE))
                .thenReturn(Optional.of(new NeedPubblicato(
                        ID_NEED,
                        "Assistenza",
                        "Emergenza",
                        "Via Roma 10, 84091 Battipaglia",
                        gravita,
                        2,
                        2,
                        "aperto")));
    }

    private void configuraPartecipantiCompleti() {
        final List<Candidatura> candidature = List.of(
                candidatura(
                        1L,
                        "completato@example.invalid",
                        CHECK_IN,
                        CHECK_OUT),
                candidatura(
                        2L,
                        "completato-2@example.invalid",
                        CHECK_IN,
                        CHECK_OUT));
        when(verificaCheckOutNeed.verificaCheckOutNeed(ID_NEED))
                .thenReturn(new EsitoVerificaCheckOutNeed(
                        candidature,
                        List.of(),
                        true,
                        List.of()));
    }

    private Candidatura candidatura(
            final Long idCandidatura,
            final String email,
            final LocalDateTime checkIn,
            final LocalDateTime checkOut) {
        return new Candidatura(
                idCandidatura,
                "ACCETTATA",
                checkIn,
                checkOut,
                0,
                email,
                "VOLONTARIO",
                ID_NEED);
    }
}
