package it.unisa.c16.raduna.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.inOrder;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

import it.unisa.c16.raduna.model.DettaglioNeed;
import it.unisa.c16.raduna.storage.CandidaturaDAO;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InOrder;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.dao.DataAccessResourceFailureException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.dao.DuplicateKeyException;

@ExtendWith(MockitoExtension.class)
class CandidaturaNeedServiceTest {

    private static final long NEED_ID = 193L;
    private static final String EMAIL = "volontario@example.invalid";
    private static final String MESSAGGIO_NON_TROVATO = "Need non trovato.";
    private static final String MESSAGGIO_GIA_CANDIDATO =
            "Hai già inviato una candidatura per questo Need.";
    private static final String MESSAGGIO_NON_CANDIDABILE =
            "Questo Need non accetta nuove candidature.";

    @Mock
    private CandidaturaDAO candidaturaDAO;

    @Mock
    private VisualizzazioneNeedService visualizzazioneNeedService;

    @InjectMocks
    private CandidaturaNeedService service;

    @Test
    @DisplayName("TC_RFGPA1_22: Need assente produce NEED_INESISTENTE in verifica")
    void verificaNeedAssenteProduceEccezione() {
        when(visualizzazioneNeedService.visualizzaDettagliNeed(NEED_ID))
                .thenReturn(Optional.empty());

        final CandidaturaNeedException eccezione = assertThrows(
                CandidaturaNeedException.class,
                () -> service.verificaCandidatura(NEED_ID, EMAIL));

        assertEquals(CandidaturaNeedException.Motivo.NEED_INESISTENTE, eccezione.motivo());
        assertEquals(MESSAGGIO_NON_TROVATO, eccezione.getMessage());
        verifyNoInteractions(candidaturaDAO);
    }

    @Test
    @DisplayName("TC_RFGPA1_23: Need assente produce NEED_INESISTENTE in registrazione")
    void registraNeedAssenteProduceEccezione() {
        when(visualizzazioneNeedService.visualizzaDettagliNeed(NEED_ID))
                .thenReturn(Optional.empty());

        final CandidaturaNeedException eccezione = assertThrows(
                CandidaturaNeedException.class,
                () -> service.registraCandidatura(NEED_ID, EMAIL));

        assertEquals(CandidaturaNeedException.Motivo.NEED_INESISTENTE, eccezione.motivo());
        assertEquals(MESSAGGIO_NON_TROVATO, eccezione.getMessage());
        verifyNoInteractions(candidaturaDAO);
    }

    @Test
    @DisplayName("TC_RFGPA1_24: candidatura esistente precede Need coperto o chiuso")
    void candidatoEsistentePrecedeNeedNonCandidabile() {
        when(visualizzazioneNeedService.visualizzaDettagliNeed(NEED_ID))
                .thenReturn(
                        Optional.of(need("coperto", 15, 15)),
                        Optional.of(need("chiuso", 1, 3)),
                        Optional.of(need("coperto", 15, 15)),
                        Optional.of(need("chiuso", 1, 3)));
        when(candidaturaDAO.esisteCandidaturaPerVolontarioENeed(EMAIL, NEED_ID))
                .thenReturn(true, true, true, true);

        verificaGiaCandidato(() -> service.verificaCandidatura(NEED_ID, EMAIL));
        verificaGiaCandidato(() -> service.verificaCandidatura(NEED_ID, EMAIL));
        verificaGiaCandidato(() -> service.registraCandidatura(NEED_ID, EMAIL));
        verificaGiaCandidato(() -> service.registraCandidatura(NEED_ID, EMAIL));

        final InOrder ordine = inOrder(visualizzazioneNeedService, candidaturaDAO);
        for (int indice = 0; indice < 4; indice++) {
            ordine.verify(visualizzazioneNeedService).visualizzaDettagliNeed(NEED_ID);
            ordine.verify(candidaturaDAO)
                    .esisteCandidaturaPerVolontarioENeed(EMAIL, NEED_ID);
        }
        verify(candidaturaDAO, never())
                .registraCandidaturaSeNeedCandidabile(EMAIL, NEED_ID);
    }

    @Test
    @DisplayName("TC_RFGPA1_25: Need chiuso non è candidabile")
    void needChiusoNonECandidabile() {
        verificaNeedNonCandidabile(need("chiuso", 1, 3));
    }

    @Test
    @DisplayName("TC_RFGPA1_26: Need coperto non è candidabile")
    void needCopertoNonECandidabile() {
        verificaNeedNonCandidabile(need("coperto", 3, 3));
    }

    @Test
    @DisplayName("TC_RFGPA1_27: Need aperto senza posti liberi non è candidabile")
    void needApertoSenzaPostiLiberiNonECandidabile() {
        verificaNeedNonCandidabile(need("aperto", 3, 3));
    }

    @Test
    @DisplayName("TC_RFGPA1_28: stato APERTO e un posto libero consentono la verifica")
    void needApertoMaiuscoloConUnPostoLiberoVieneRestituito() {
        final DettaglioNeed need = need("APERTO", 2, 3);
        when(visualizzazioneNeedService.visualizzaDettagliNeed(NEED_ID))
                .thenReturn(Optional.of(need));
        when(candidaturaDAO.esisteCandidaturaPerVolontarioENeed(EMAIL, NEED_ID))
                .thenReturn(false);

        final DettaglioNeed risultato = service.verificaCandidatura(NEED_ID, EMAIL);

        assertSame(need, risultato);
        verify(candidaturaDAO, never())
                .registraCandidaturaSeNeedCandidabile(EMAIL, NEED_ID);
    }

    @Test
    @DisplayName("TC_RFGPA1_29: registrazione valida esegue le verifiche prima dell'inserimento")
    void registraDopoVerificheEInserimentoRiuscito() {
        when(visualizzazioneNeedService.visualizzaDettagliNeed(NEED_ID))
                .thenReturn(Optional.of(need("aperto", 2, 3)));
        when(candidaturaDAO.esisteCandidaturaPerVolontarioENeed(EMAIL, NEED_ID))
                .thenReturn(false);
        when(candidaturaDAO.registraCandidaturaSeNeedCandidabile(EMAIL, NEED_ID))
                .thenReturn(1);

        service.registraCandidatura(NEED_ID, EMAIL);

        final InOrder ordine = inOrder(visualizzazioneNeedService, candidaturaDAO);
        ordine.verify(visualizzazioneNeedService).visualizzaDettagliNeed(NEED_ID);
        ordine.verify(candidaturaDAO).esisteCandidaturaPerVolontarioENeed(EMAIL, NEED_ID);
        ordine.verify(candidaturaDAO)
                .registraCandidaturaSeNeedCandidabile(EMAIL, NEED_ID);
    }

    @Test
    @DisplayName("TC_RFGPA1_30: zero righe inserite segnala indisponibilità senza rileggere il Need")
    void inserimentoZeroRigheNonRileggeNeed() {
        when(visualizzazioneNeedService.visualizzaDettagliNeed(NEED_ID))
                .thenReturn(Optional.of(need("aperto", 2, 3)));
        when(candidaturaDAO.esisteCandidaturaPerVolontarioENeed(EMAIL, NEED_ID))
                .thenReturn(false);
        when(candidaturaDAO.registraCandidaturaSeNeedCandidabile(EMAIL, NEED_ID))
                .thenReturn(0);

        final CandidaturaNeedException eccezione = assertThrows(
                CandidaturaNeedException.class,
                () -> service.registraCandidatura(NEED_ID, EMAIL));

        assertEquals(
                CandidaturaNeedException.Motivo.NEED_NON_CANDIDABILE,
                eccezione.motivo());
        assertEquals(MESSAGGIO_NON_CANDIDABILE, eccezione.getMessage());
        verify(visualizzazioneNeedService).visualizzaDettagliNeed(NEED_ID);
    }

    @Test
    @DisplayName("TC_RFGPA1_31: DuplicateKeyException diventa GIA_CANDIDATO")
    void chiaveDuplicataDiventaGiaCandidato() {
        when(visualizzazioneNeedService.visualizzaDettagliNeed(NEED_ID))
                .thenReturn(Optional.of(need("aperto", 2, 3)));
        when(candidaturaDAO.esisteCandidaturaPerVolontarioENeed(EMAIL, NEED_ID))
                .thenReturn(false);
        when(candidaturaDAO.registraCandidaturaSeNeedCandidabile(EMAIL, NEED_ID))
                .thenThrow(new DuplicateKeyException("duplicato"));

        final CandidaturaNeedException eccezione = assertThrows(
                CandidaturaNeedException.class,
                () -> service.registraCandidatura(NEED_ID, EMAIL));

        assertEquals(CandidaturaNeedException.Motivo.GIA_CANDIDATO, eccezione.motivo());
        assertEquals(MESSAGGIO_GIA_CANDIDATO, eccezione.getMessage());
    }

    @Test
    @DisplayName("TC_RFGPA1_32: DataIntegrityViolationException non viene convertita")
    void violazioneIntegritaDatiVienePropagata() {
        final DataIntegrityViolationException errore =
                new DataIntegrityViolationException("vincolo dati");
        configuraInserimento(errore);

        assertSame(errore, assertThrows(
                DataIntegrityViolationException.class,
                () -> service.registraCandidatura(NEED_ID, EMAIL)));
    }

    @Test
    @DisplayName("TC_RFGPA1_33: altra DataAccessException viene propagata")
    void erroreAccessoDatiVienePropagato() {
        final DataAccessResourceFailureException errore =
                new DataAccessResourceFailureException("errore accesso dati");
        configuraInserimento(errore);

        assertSame(errore, assertThrows(
                DataAccessResourceFailureException.class,
                () -> service.registraCandidatura(NEED_ID, EMAIL)));
    }

    private void verificaNeedNonCandidabile(final DettaglioNeed need) {
        when(visualizzazioneNeedService.visualizzaDettagliNeed(NEED_ID))
                .thenReturn(Optional.of(need));
        when(candidaturaDAO.esisteCandidaturaPerVolontarioENeed(EMAIL, NEED_ID))
                .thenReturn(false);

        final CandidaturaNeedException eccezione = assertThrows(
                CandidaturaNeedException.class,
                () -> service.verificaCandidatura(NEED_ID, EMAIL));

        assertEquals(
                CandidaturaNeedException.Motivo.NEED_NON_CANDIDABILE,
                eccezione.motivo());
        assertEquals(MESSAGGIO_NON_CANDIDABILE, eccezione.getMessage());
        verify(candidaturaDAO, never())
                .registraCandidaturaSeNeedCandidabile(EMAIL, NEED_ID);
    }

    private void verificaGiaCandidato(final Runnable richiesta) {
        final CandidaturaNeedException eccezione = assertThrows(
                CandidaturaNeedException.class, richiesta::run);

        assertEquals(CandidaturaNeedException.Motivo.GIA_CANDIDATO, eccezione.motivo());
        assertEquals(MESSAGGIO_GIA_CANDIDATO, eccezione.getMessage());
    }

    private void configuraInserimento(final RuntimeException errore) {
        when(visualizzazioneNeedService.visualizzaDettagliNeed(NEED_ID))
                .thenReturn(Optional.of(need("aperto", 2, 3)));
        when(candidaturaDAO.esisteCandidaturaPerVolontarioENeed(EMAIL, NEED_ID))
                .thenReturn(false);
        when(candidaturaDAO.registraCandidaturaSeNeedCandidabile(EMAIL, NEED_ID))
                .thenThrow(errore);
    }

    private DettaglioNeed need(
            final String stato,
            final int assegnati,
            final int richiesti) {
        return new DettaglioNeed(
                NEED_ID,
                "Need di prova",
                "Emergenza di prova",
                "Logistica",
                "Via di prova",
                "Descrizione di prova",
                "Alta",
                List.of(),
                List.of(),
                richiesti,
                assegnati,
                stato);
    }
}
