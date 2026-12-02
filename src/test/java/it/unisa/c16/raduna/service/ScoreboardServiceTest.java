package it.unisa.c16.raduna.service;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.spy;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.verifyNoMoreInteractions;
import static org.mockito.Mockito.when;

import it.unisa.c16.raduna.model.Candidatura;
import it.unisa.c16.raduna.storage.CandidaturaDAO;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.NullSource;
import org.junit.jupiter.params.provider.ValueSource;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class ScoreboardServiceTest {

    private static final LocalDateTime CHECK_IN =
            LocalDateTime.of(2026, 12, 2, 10, 0);
    private static final LocalDateTime CHECK_OUT =
            LocalDateTime.of(2026, 12, 2, 11, 0);

    @Mock
    private CandidaturaDAO candidaturaDAO;

    @InjectMocks
    private ScoreboardService scoreboardService;

    @ParameterizedTest
    @CsvSource({
        "' alta ', 30",
        "MeDia, 20",
        "BASSA, 10"
    })
    void assegnaPuntiVolontariNormalizzaGravitaEAssegnaPunti(
            final String gravita,
            final int puntiAttesi) {
        final Candidatura candidatura =
                candidatura(1L, CHECK_IN, CHECK_OUT);
        when(candidaturaDAO.aggiornaPuntiOttenuti(1L, puntiAttesi)).thenReturn(1);

        scoreboardService.assegnaPuntiVolontari(
                List.of(candidatura), gravita);

        verify(candidaturaDAO, times(1))
                .aggiornaPuntiOttenuti(1L, puntiAttesi);
        verifyNoMoreInteractions(candidaturaDAO);
    }

    @ParameterizedTest
    @ValueSource(strings = {"ESTREMA", "ALTA_MEDIA", ""})
    void assegnaPuntiVolontariRifiutaGravitaNonValida(final String gravita) {
        final Candidatura candidatura =
                candidatura(1L, CHECK_IN, CHECK_OUT);

        assertThrows(
                IllegalArgumentException.class,
                () -> scoreboardService.assegnaPuntiVolontari(
                        List.of(candidatura), gravita));

        verifyNoInteractions(candidaturaDAO);
    }

    @Test
    void assegnaPuntiVolontariRifiutaCheckOutPrecedenteAlCheckIn() {
        final Candidatura candidatura = candidatura(
                1L,
                CHECK_IN,
                LocalDateTime.of(2026, 12, 2, 9, 0));

        assertThrows(
                IllegalArgumentException.class,
                () -> scoreboardService.assegnaPuntiVolontari(
                        List.of(candidatura), "ALTA"));

        verifyNoInteractions(candidaturaDAO);
    }

    @Test
    void assegnaPuntiVolontariRifiutaCheckOutSenzaCheckIn() {
        final Candidatura candidatura = candidatura(1L, null, CHECK_OUT);

        assertThrows(
                IllegalArgumentException.class,
                () -> scoreboardService.assegnaPuntiVolontari(
                        List.of(candidatura), "ALTA"));

        verifyNoInteractions(candidaturaDAO);
    }

    @Test
    void assegnaPuntiVolontariIgnoraCandidaturaSenzaCheckInECheckOut() {
        final Candidatura candidatura = candidatura(1L, null, null);

        scoreboardService.assegnaPuntiVolontari(
                List.of(candidatura), "ALTA");

        verifyNoInteractions(candidaturaDAO);
    }

    @Test
    void onNeedClosedDelegaAssegnazionePunti() {
        final Candidatura candidatura =
                candidatura(1L, CHECK_IN, CHECK_OUT);
        final ScoreboardService scoreboardServiceSpy = spy(scoreboardService);
        when(candidaturaDAO.aggiornaPuntiOttenuti(1L, 30)).thenReturn(1);

        scoreboardServiceSpy.onNeedClosed(List.of(candidatura), "ALTA");

        verify(scoreboardServiceSpy, times(1))
                .assegnaPuntiVolontari(List.of(candidatura), "ALTA");
        verify(candidaturaDAO, times(1)).aggiornaPuntiOttenuti(1L, 30);
        verifyNoMoreInteractions(candidaturaDAO);
    }

    @Test
    void assegnaPuntiVolontariIgnoraCandidaturaConSoloCheckIn() {
        final Candidatura completa = candidatura(1L, CHECK_IN, CHECK_OUT);
        final Candidatura conSoloCheckIn =
                candidatura(2L, CHECK_IN, null);
        when(candidaturaDAO.aggiornaPuntiOttenuti(1L, 30)).thenReturn(1);

        scoreboardService.assegnaPuntiVolontari(
                List.of(completa, conSoloCheckIn), "ALTA");

        verify(candidaturaDAO, times(1)).aggiornaPuntiOttenuti(1L, 30);
        verifyNoMoreInteractions(candidaturaDAO);
    }

    @ParameterizedTest
    @NullSource
    void assegnaPuntiVolontariRifiutaGravitaNull(final String gravita) {
        assertThrows(
                IllegalArgumentException.class,
                () -> scoreboardService.assegnaPuntiVolontari(
                        List.of(candidatura(1L, CHECK_IN, CHECK_OUT)), gravita));

        verifyNoInteractions(candidaturaDAO);
    }

    @Test
    void assegnaPuntiVolontariRifiutaListaNull() {
        assertThrows(
                IllegalArgumentException.class,
                () -> scoreboardService.assegnaPuntiVolontari(null, "ALTA"));

        verifyNoInteractions(candidaturaDAO);
    }

    @Test
    void assegnaPuntiVolontariRifiutaElementoNullNellaLista() {
        final Candidatura valida = candidatura(1L, CHECK_IN, CHECK_OUT);

        assertThrows(
                IllegalArgumentException.class,
                () -> scoreboardService.assegnaPuntiVolontari(
                        Arrays.asList(valida, null), "ALTA"));

        verifyNoInteractions(candidaturaDAO);
    }

    @ParameterizedTest
    @NullSource
    @ValueSource(longs = {0L, -1L})
    void assegnaPuntiVolontariRifiutaIdNonValido(
            final Long idCandidatura) {
        final Candidatura candidatura =
                candidatura(idCandidatura, CHECK_IN, CHECK_OUT);

        assertThrows(
                IllegalArgumentException.class,
                () -> scoreboardService.assegnaPuntiVolontari(
                        List.of(candidatura), "ALTA"));

        verifyNoInteractions(candidaturaDAO);
    }

    @Test
    void assegnaPuntiVolontariSegnalaFallimentoAggiornamentoDatabase() {
        final Candidatura candidatura =
                candidatura(1L, CHECK_IN, CHECK_OUT);
        when(candidaturaDAO.aggiornaPuntiOttenuti(anyLong(), anyInt()))
                .thenReturn(0);

        assertThrows(
                IllegalStateException.class,
                () -> scoreboardService.assegnaPuntiVolontari(
                        List.of(candidatura), "ALTA"));

        verify(candidaturaDAO, times(1)).aggiornaPuntiOttenuti(1L, 30);
        verifyNoMoreInteractions(candidaturaDAO);
    }

    private Candidatura candidatura(
            final Long idCandidatura,
            final LocalDateTime dataOraCheckIn,
            final LocalDateTime dataOraCheckOut) {
        return new Candidatura(
                idCandidatura,
                "ACCETTATA",
                dataOraCheckIn,
                dataOraCheckOut,
                0,
                "tester@example.invalid",
                "VOLONTARIO",
                10L);
    }
}
