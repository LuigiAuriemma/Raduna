package it.unisa.c16.raduna.storage;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import it.unisa.c16.raduna.model.VoceScoreboard;
import java.sql.ResultSet;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.ArgumentMatchers;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;

@ExtendWith(MockitoExtension.class)
class CandidaturaFiltraggioDAOTest {

    @Mock
    private JdbcTemplate jdbcTemplate;

    @Mock
    private ResultSet resultSet;

    @InjectMocks
    private CandidaturaDAO candidaturaDAO;

    @Test
    @DisplayName("TC_GS_1_5 - La classifica filtrata mappa le righe e usa SQL parametrizzato")
    void tcGs1n5MappaRisultatiEVerificaQueryParametrizzata() throws Exception {
        when(resultSet.getString("nome")).thenReturn("Ada", "Luca");
        when(resultSet.getString("cognome")).thenReturn("Bianchi", "Rossi");
        when(resultSet.getInt("puntiTotali")).thenReturn(80, 40);
        when(jdbcTemplate.query(
                anyString(),
                ArgumentMatchers.<RowMapper<VoceScoreboard>>any(),
                any(Object[].class)))
                .thenAnswer(invocation -> {
                    final RowMapper<VoceScoreboard> rowMapper = invocation.getArgument(1);
                    return List.of(
                            rowMapper.mapRow(resultSet, 0),
                            rowMapper.mapRow(resultSet, 1));
                });

        final List<VoceScoreboard> risultato =
                candidaturaDAO.recuperaClassificaPerCategoria("Terremoto");

        assertEquals(
                List.of(
                        new VoceScoreboard(1, "Ada", "Bianchi", 80),
                        new VoceScoreboard(2, "Luca", "Rossi", 40)),
                risultato);

        final ArgumentCaptor<String> queryCaptor = ArgumentCaptor.forClass(String.class);
        final ArgumentCaptor<Object[]> parametriCaptor =
                ArgumentCaptor.forClass(Object[].class);
        verify(jdbcTemplate).query(
                queryCaptor.capture(),
                ArgumentMatchers.<RowMapper<VoceScoreboard>>any(),
                parametriCaptor.capture());
        assertArrayEquals(new Object[] {"Terremoto"}, parametriCaptor.getValue());

        final String sql = queryCaptor.getValue().replaceAll("\\s+", " ")
                .toUpperCase(Locale.ROOT);
        final String select = sql.substring(0, sql.indexOf(" FROM "));
        assertAll(
                () -> assertTrue(sql.contains("INNER JOIN CANDIDATURA C")),
                () -> assertTrue(sql.contains("INNER JOIN NEED N")),
                () -> assertTrue(sql.contains("INNER JOIN EMERGENZA E")),
                () -> assertTrue(sql.contains("U.TIPOUTENTE = 'VOLONTARIO'")),
                () -> assertTrue(sql.contains("U.VISIBILITASCOREBOARD = TRUE")),
                () -> assertTrue(sql.contains("E.NOMECATEGORIA = ?")),
                () -> assertTrue(sql.contains("HAVING SUM(C.PUNTIOTTENUTI) > 0")),
                () -> assertTrue(sql.contains(
                        "ORDER BY PUNTITOTALI DESC, U.COGNOME ASC, U.NOME ASC, U.EMAIL ASC")),
                () -> assertFalse(select.contains("EMAIL")));
    }

    @Test
    @DisplayName("TC_GS_1_4 - Nessun risultato per categoria restituisce una lista vuota")
    void tcGs1n4RestituisceListaVuotaPerCategoriaSenzaPunteggi() {
        when(jdbcTemplate.query(
                anyString(),
                ArgumentMatchers.<RowMapper<VoceScoreboard>>any(),
                any(Object[].class)))
                .thenReturn(List.<VoceScoreboard>of());

        assertEquals(
                List.of(),
                candidaturaDAO.recuperaClassificaPerCategoria("Alluvione"));
    }
}
