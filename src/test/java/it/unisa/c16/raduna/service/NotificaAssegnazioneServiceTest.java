package it.unisa.c16.raduna.service;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

import it.unisa.c16.raduna.model.DettaglioIncarico;
import it.unisa.c16.raduna.storage.NotificaAssegnazioneDAO;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.context.ApplicationEventPublisher;

@ExtendWith(MockitoExtension.class)
class NotificaAssegnazioneServiceTest {

    @Mock
    private ApplicationEventPublisher eventPublisher;

    @Mock
    private NotificaAssegnazioneDAO notificaAssegnazioneDAO;

    @InjectMocks
    private NotificaAssegnazioneService notificaAssegnazioneService;

    @Test
    @DisplayName("Pubblica l'evento per una candidatura identificata da ID positivo")
    void pubblicaEventoPerCandidaturaValida() {
        final long idCandidatura = 17L;

        notificaAssegnazioneService.notificaAssegnazione(idCandidatura);

        verify(eventPublisher).publishEvent(new AssegnazioneAccettataEvent(idCandidatura));
    }

    @Test
    @DisplayName("Rifiuta ID non positivi senza pubblicare eventi")
    void rifiutaIdCandidaturaNonPositivi() {
        assertAll(
                () -> assertThrows(
                        IllegalArgumentException.class,
                        () -> notificaAssegnazioneService.notificaAssegnazione(0L)),
                () -> assertThrows(
                        IllegalArgumentException.class,
                        () -> notificaAssegnazioneService.notificaAssegnazione(-1L)));

        verifyNoInteractions(eventPublisher);
    }

    @Test
    @DisplayName("Restituisce vuoto per ID o email del volontario non validi")
    void rifiutaInputNonValidiPerIlRecuperoDelDettaglio() {
        assertAll(
                () -> assertEquals(
                        Optional.empty(),
                        notificaAssegnazioneService.recuperaDettaglioIncarico(
                                0L,
                                "volontario@example.invalid")),
                () -> assertEquals(
                        Optional.empty(),
                        notificaAssegnazioneService.recuperaDettaglioIncarico(
                                -1L,
                                "volontario@example.invalid")),
                () -> assertEquals(
                        Optional.empty(),
                        notificaAssegnazioneService.recuperaDettaglioIncarico(
                                17L,
                                null)),
                () -> assertEquals(
                        Optional.empty(),
                        notificaAssegnazioneService.recuperaDettaglioIncarico(
                                17L,
                                " \t ")));

        verifyNoInteractions(notificaAssegnazioneDAO);
    }

    @Test
    @DisplayName("Normalizza l'email prima di delegare al DAO")
    void recuperaDettaglioConEmailNormalizzata() {
        final DettaglioIncarico dettaglio = new DettaglioIncarico(
                17L,
                42L,
                "Frana sulla Statale",
                "Intervento per la messa in sicurezza della strada.",
                "Elevata",
                "SS 163 Amalfitana, km 32",
                "84017",
                "Positano",
                List.of("Pale"));
        when(notificaAssegnazioneDAO.findIncaricoByCandidaturaIdAndVolontario(
                17L,
                "volontario@example.invalid"))
                .thenReturn(Optional.of(dettaglio));

        assertEquals(
                Optional.of(dettaglio),
                notificaAssegnazioneService.recuperaDettaglioIncarico(
                        17L,
                        "  volontario@example.invalid  "));

        verify(notificaAssegnazioneDAO).findIncaricoByCandidaturaIdAndVolontario(
                17L,
                "volontario@example.invalid");
    }
}
