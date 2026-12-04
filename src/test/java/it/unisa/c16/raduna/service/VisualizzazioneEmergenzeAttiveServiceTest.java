package it.unisa.c16.raduna.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import it.unisa.c16.raduna.model.EmergenzaAttivaConNeed;
import it.unisa.c16.raduna.model.NeedAperto;
import it.unisa.c16.raduna.storage.VisualizzazioneEmergenzeAttiveDAO;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class VisualizzazioneEmergenzeAttiveServiceTest {

    @Mock
    private VisualizzazioneEmergenzeAttiveDAO dao;

    @InjectMocks
    private VisualizzazioneEmergenzeAttiveService service;

    @Test
    @DisplayName("Delega al DAO e restituisce una lista immutabile")
    void restituisceEmergenzeInUnaListaImmutabile() {
        final NeedAperto need = new NeedAperto(
                101L,
                "Rimozione detriti",
                "Liberare la strada.",
                "Via Esempio 12, 00000 Localita Need",
                "alta",
                4,
                2,
                "aperto");
        final EmergenzaAttivaConNeed emergenza = new EmergenzaAttivaConNeed(
                10L,
                "Alluvione costiera",
                "Costa",
                LocalDate.of(2026, 12, 1),
                "Alluvione",
                "attiva",
                List.of(need));
        final List<EmergenzaAttivaConNeed> risultatiDao =
                new ArrayList<>(List.of(emergenza));
        when(dao.findEmergenzeAttiveConNeedAperti()).thenReturn(risultatiDao);

        final List<EmergenzaAttivaConNeed> risultato =
                service.visualizzaEmergenzeAttive();
        risultatiDao.clear();

        assertEquals(List.of(emergenza), risultato);
        assertThrows(
                UnsupportedOperationException.class,
                () -> risultato.add(emergenza));
        verify(dao).findEmergenzeAttiveConNeedAperti();
    }

    @Test
    @DisplayName("Restituisce una lista vuota quando non ci sono emergenze")
    void restituisceListaVuota() {
        when(dao.findEmergenzeAttiveConNeedAperti()).thenReturn(List.of());

        assertEquals(List.of(), service.visualizzaEmergenzeAttive());
        verify(dao).findEmergenzeAttiveConNeedAperti();
    }
}
