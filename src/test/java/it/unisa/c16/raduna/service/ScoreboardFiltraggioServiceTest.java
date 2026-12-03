package it.unisa.c16.raduna.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

import it.unisa.c16.raduna.model.VoceScoreboard;
import it.unisa.c16.raduna.storage.CandidaturaDAO;
import it.unisa.c16.raduna.storage.CategoriaDao;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullSource;
import org.junit.jupiter.params.provider.ValueSource;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.dao.DataAccessException;
import org.springframework.dao.DataAccessResourceFailureException;

@ExtendWith(MockitoExtension.class)
class ScoreboardFiltraggioServiceTest {

    @Mock
    private CandidaturaDAO candidaturaDAO;

    @Mock
    private CategoriaDao categoriaDao;

    @InjectMocks
    private ScoreboardService scoreboardService;

    @Test
    @DisplayName("categorieDisponibili delega al DAO e restituisce una lista immutabile")
    void categorieDisponibiliDelegaAlDaoEProteggeLaLista() {
        final List<String> categorie = new ArrayList<>(List.of("Alluvione", "Terremoto"));
        when(categoriaDao.findAll()).thenReturn(categorie);

        final List<String> risultato = scoreboardService.categorieDisponibili();

        assertEquals(categorie, risultato);
        assertThrows(UnsupportedOperationException.class, () -> risultato.add("Frana"));
        verify(categoriaDao).findAll();
    }

    @ParameterizedTest
    @NullSource
    @ValueSource(strings = {"", "   "})
    @DisplayName("TC_GS_1_2 - Rifiuta una categoria nulla, vuota o di soli spazi")
    void tcGs1n2RifiutaCategoriaNullaVuotaOSoloSpazi(final String categoria) {
        final FiltroScoreboardException exception = assertThrows(
                FiltroScoreboardException.class,
                () -> scoreboardService.filtraScoreboardPerCategoria(categoria));

        assertEquals("Seleziona una categoria.", exception.getMessage());
        verifyNoInteractions(categoriaDao, candidaturaDAO);
    }

    @Test
    @DisplayName("TC_GS_1_2 - Rifiuta una categoria inesistente")
    void tcGs1n2RifiutaCategoriaInesistenteSenzaInterrogareLaClassifica() {
        when(categoriaDao.existsByName("Atlantide")).thenReturn(false);

        final FiltroScoreboardException exception = assertThrows(
                FiltroScoreboardException.class,
                () -> scoreboardService.filtraScoreboardPerCategoria("Atlantide"));

        assertEquals("La categoria selezionata non è valida.", exception.getMessage());
        verify(categoriaDao).existsByName("Atlantide");
        verifyNoInteractions(candidaturaDAO);
    }

    @Test
    @DisplayName("TC_GS_1_3 - Propaga l'errore tecnico del DAO")
    void tcGs1n3PropagaErroreTecnicoDelDao() {
        when(categoriaDao.existsByName("Terremoto")).thenReturn(true);
        final DataAccessException errore =
                new DataAccessResourceFailureException("database non disponibile");
        when(candidaturaDAO.recuperaClassificaPerCategoria("Terremoto"))
                .thenThrow(errore);

        final DataAccessException risultato = assertThrows(
                DataAccessException.class,
                () -> scoreboardService.filtraScoreboardPerCategoria("Terremoto"));

        assertSame(errore, risultato);
        verify(categoriaDao).existsByName("Terremoto");
        verify(candidaturaDAO).recuperaClassificaPerCategoria("Terremoto");
    }

    @Test
    @DisplayName("TC_GS_1_4 - Una classifica filtrata vuota è immutabile")
    void tcGs1n4RestituisceClassificaVuotaImmutabile() {
        when(categoriaDao.existsByName("Alluvione")).thenReturn(true);
        when(candidaturaDAO.recuperaClassificaPerCategoria("Alluvione"))
                .thenReturn(new ArrayList<>());

        final List<VoceScoreboard> risultato =
                scoreboardService.filtraScoreboardPerCategoria("Alluvione");

        assertEquals(List.of(), risultato);
        assertThrows(
                UnsupportedOperationException.class,
                () -> risultato.add(new VoceScoreboard(1, "Ada", "Bianchi", 10)));
        verify(categoriaDao).existsByName("Alluvione");
        verify(candidaturaDAO).recuperaClassificaPerCategoria("Alluvione");
    }

    @Test
    @DisplayName("TC_GS_1_5 - Normalizza la categoria e conserva l'ordine del DAO")
    void tcGs1n5NormalizzaCategoriaEConservaOrdineImmutabile() {
        final List<VoceScoreboard> classifica = new ArrayList<>(List.of(
                new VoceScoreboard(1, "Ada", "Bianchi", 80),
                new VoceScoreboard(2, "Luca", "Rossi", 40)));
        when(categoriaDao.existsByName("Terremoto")).thenReturn(true);
        when(candidaturaDAO.recuperaClassificaPerCategoria("Terremoto"))
                .thenReturn(classifica);

        final List<VoceScoreboard> risultato =
                scoreboardService.filtraScoreboardPerCategoria(" Terremoto ");

        assertEquals(classifica, risultato);
        assertThrows(
                UnsupportedOperationException.class,
                () -> risultato.add(new VoceScoreboard(3, "Marta", "Verdi", 0)));
        verify(categoriaDao).existsByName("Terremoto");
        verify(candidaturaDAO).recuperaClassificaPerCategoria("Terremoto");
    }
}
