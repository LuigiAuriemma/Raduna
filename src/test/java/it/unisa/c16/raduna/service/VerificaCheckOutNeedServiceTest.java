package it.unisa.c16.raduna.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoMoreInteractions;
import static org.mockito.Mockito.when;

import it.unisa.c16.raduna.model.Candidatura;
import it.unisa.c16.raduna.storage.CandidaturaDAO;
import java.time.LocalDateTime;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class VerificaCheckOutNeedServiceTest {

    private static final long ID_NEED = 10L;
    private static final LocalDateTime CHECK_IN =
            LocalDateTime.of(2026, 12, 3, 10, 0);
    private static final LocalDateTime CHECK_OUT =
            LocalDateTime.of(2026, 12, 3, 11, 0);

    @Mock
    private CandidaturaDAO candidaturaDAO;

    @InjectMocks
    private VerificaCheckOutNeedService verificaCheckOutNeedService;

    @Test
    @DisplayName("TC_GN6_1: un assegnato senza check-in non blocca la chiusura")
    void ignoraAssegnatoSenzaCheckInQuandoTuttiIPresentiHannoCheckout() {
        when(candidaturaDAO.findByNeedForClosure(ID_NEED)).thenReturn(List.of(
                candidatura(1L, "partecipante1@example.invalid", CHECK_IN, CHECK_OUT),
                candidatura(2L, "partecipante2@example.invalid", CHECK_IN, CHECK_OUT),
                candidatura(3L, "assente@example.invalid", null, null)));

        final EsitoVerificaCheckOutNeed esito =
                verificaCheckOutNeedService.verificaCheckOutNeed(ID_NEED);

        assertTrue(esito.tuttiIPartecipantiHannoCheckout());
        assertTrue(esito.volontariSenzaCheckout().isEmpty());
        verify(candidaturaDAO).findByNeedForClosure(ID_NEED);
        verifyNoMoreInteractions(candidaturaDAO);
    }

    @Test
    @DisplayName("TC_GN6_2: segnala solo i partecipanti senza check-out")
    void segnalaPartecipanteSenzaCheckoutMaIgnoraAssegnatoSenzaCheckIn() {
        when(candidaturaDAO.findByNeedForClosure(ID_NEED)).thenReturn(List.of(
                candidatura(1L, "completato@example.invalid", CHECK_IN, CHECK_OUT),
                candidatura(2L, "senza-checkout@example.invalid", CHECK_IN, null),
                candidatura(3L, "assente@example.invalid", null, null)));

        final EsitoVerificaCheckOutNeed esito =
                verificaCheckOutNeedService.verificaCheckOutNeed(ID_NEED);

        assertFalse(esito.tuttiIPartecipantiHannoCheckout());
        assertEquals(
                List.of("senza-checkout@example.invalid"),
                esito.volontariSenzaCheckout());
        verify(candidaturaDAO).findByNeedForClosure(ID_NEED);
        verifyNoMoreInteractions(candidaturaDAO);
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
