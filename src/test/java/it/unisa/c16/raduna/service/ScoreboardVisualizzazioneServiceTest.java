package it.unisa.c16.raduna.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import it.unisa.c16.raduna.model.VoceScoreboard;
import it.unisa.c16.raduna.storage.CandidaturaDAO;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class ScoreboardVisualizzazioneServiceTest {

    @Mock
    private CandidaturaDAO candidaturaDAO;

    @InjectMocks
    private ScoreboardService scoreboardService;

    @Test
    @DisplayName("La classifica conserva ordine e valori forniti dal DAO")
    void visualizzaScoreboardConservaOrdineEValori() {
        final List<VoceScoreboard> voci = new ArrayList<>(List.of(
                new VoceScoreboard(1, "Anna", "Bianchi", 50),
                new VoceScoreboard(2, "Luca", "Bianchi", 50),
                new VoceScoreboard(3, "Rosa", "Rossi", 0)));
        when(candidaturaDAO.recuperaClassificaGenerale()).thenReturn(voci);

        final List<VoceScoreboard> risultato = scoreboardService.visualizzaScoreboard();

        assertEquals(voci, risultato);
        assertThrows(
                UnsupportedOperationException.class,
                () -> risultato.add(new VoceScoreboard(4, "Marta", "Verdi", 0)));
        verify(candidaturaDAO).recuperaClassificaGenerale();
    }

    @Test
    @DisplayName("Una classifica senza volontari restituisce una lista vuota")
    void visualizzaScoreboardRestituisceListaVuota() {
        when(candidaturaDAO.recuperaClassificaGenerale()).thenReturn(new ArrayList<>());

        final List<VoceScoreboard> risultato = scoreboardService.visualizzaScoreboard();

        assertEquals(List.of(), risultato);
        assertThrows(
                UnsupportedOperationException.class,
                () -> risultato.add(new VoceScoreboard(1, "Marta", "Verdi", 0)));
        verify(candidaturaDAO).recuperaClassificaGenerale();
    }
}
