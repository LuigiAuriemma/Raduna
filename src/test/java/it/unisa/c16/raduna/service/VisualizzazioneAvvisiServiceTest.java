package it.unisa.c16.raduna.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import it.unisa.c16.raduna.model.AvvisoPubblicato;
import it.unisa.c16.raduna.storage.AvvisoDao;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.dao.DataAccessResourceFailureException;
import org.springframework.transaction.annotation.Transactional;

@ExtendWith(MockitoExtension.class)
class VisualizzazioneAvvisiServiceTest {

    @Mock
    private AvvisoDao avvisoDao;

    @InjectMocks
    private VisualizzazioneAvvisiService service;

    @Test
    @DisplayName("TC_RFGSI3_12: restituisce gli avvisi nello stesso ordine con una chiamata")
    void restituisceAvvisiNelloStessoOrdineConUnaChiamata() {
        final List<AvvisoPubblicato> avvisi = List.of(
                avviso("Primo avviso"),
                avviso("Secondo avviso"),
                avviso("Terzo avviso"));
        when(avvisoDao.findByEmergenzeAttive()).thenReturn(avvisi);

        assertEquals(avvisi, service.visualizzaAvvisi());

        verify(avvisoDao, times(1)).findByEmergenzeAttive();
    }

    @Test
    @DisplayName("TC_RFGSI3_13: elenco vuoto restituisce una lista vuota non null")
    void elencoVuotoRestituisceListaVuotaNonNull() {
        when(avvisoDao.findByEmergenzeAttive()).thenReturn(List.of());

        final List<AvvisoPubblicato> risultato = service.visualizzaAvvisi();

        assertNotNull(risultato);
        assertEquals(List.of(), risultato);
    }

    @Test
    @DisplayName("TC_RFGSI3_14: elenco restituito non modificabile")
    void elencoRestituitoNonEModificabile() {
        final List<AvvisoPubblicato> avvisi = new ArrayList<>(
                List.of(avviso("Avviso fittizio")));
        when(avvisoDao.findByEmergenzeAttive()).thenReturn(avvisi);

        final List<AvvisoPubblicato> risultato = service.visualizzaAvvisi();

        assertThrows(
                UnsupportedOperationException.class,
                () -> risultato.add(avviso("Altro avviso fittizio")));
    }

    @Test
    @DisplayName("TC_RFGSI3_15: eccezione DataAccessException del DAO propagata")
    void eccezioneDataAccessDelDaoVienePropagata() {
        final DataAccessResourceFailureException errore =
                new DataAccessResourceFailureException("errore fittizio");
        when(avvisoDao.findByEmergenzeAttive()).thenThrow(errore);

        assertSame(errore, assertThrows(
                DataAccessResourceFailureException.class,
                service::visualizzaAvvisi));
    }

    @Test
    @DisplayName("TC_RFGSI3_16: visualizzaAvvisi è transazionale in sola lettura")
    void visualizzaAvvisiETransazionaleInSolaLettura() throws NoSuchMethodException {
        final Transactional annotazione = VisualizzazioneAvvisiService.class
                .getMethod("visualizzaAvvisi")
                .getAnnotation(Transactional.class);

        assertNotNull(annotazione);
        assertTrue(annotazione.readOnly());
    }

    private AvvisoPubblicato avviso(final String titolo) {
        return new AvvisoPubblicato(
                titolo,
                "Testo fittizio",
                LocalDateTime.of(2026, 12, 4, 13, 45),
                "Emergenza fittizia",
                "Categoria fittizia",
                "Ente fittizio");
    }
}
