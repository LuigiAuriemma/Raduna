package it.unisa.c16.raduna.storage;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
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
class CandidaturaDAOTest {

    @Mock
    private JdbcTemplate jdbcTemplate;

    @Mock
    private ResultSet resultSet;

    @InjectMocks
    private CandidaturaDAO candidaturaDAO;

    @Test
    @DisplayName("La classifica mappa le righe con posizione progressiva e punti zero")
    void recuperaClassificaGeneraleMappaRigheEPosizioni() throws Exception {
        when(resultSet.getString("nome")).thenReturn("Anna", "Luca", "Rosa");
        when(resultSet.getString("cognome")).thenReturn("Bianchi", "Bianchi", "Rossi");
        when(resultSet.getInt("puntiTotali")).thenReturn(50, 50, 0);
        when(jdbcTemplate.query(
                anyString(),
                ArgumentMatchers.<RowMapper<VoceScoreboard>>any()))
                .thenAnswer(invocation -> {
                    final RowMapper<VoceScoreboard> rowMapper = invocation.getArgument(1);
                    return List.of(
                            rowMapper.mapRow(resultSet, 0),
                            rowMapper.mapRow(resultSet, 1),
                            rowMapper.mapRow(resultSet, 2));
                });

        final List<VoceScoreboard> risultato =
                candidaturaDAO.recuperaClassificaGenerale();

        assertEquals(
                List.of(
                        new VoceScoreboard(1, "Anna", "Bianchi", 50),
                        new VoceScoreboard(2, "Luca", "Bianchi", 50),
                        new VoceScoreboard(3, "Rosa", "Rossi", 0)),
                risultato);

        final ArgumentCaptor<String> sqlCaptor = ArgumentCaptor.forClass(String.class);
        verify(jdbcTemplate).query(
                sqlCaptor.capture(),
                ArgumentMatchers.<RowMapper<VoceScoreboard>>any());
        final String sql = sqlCaptor.getValue().replaceAll("\\s+", " ")
                .toUpperCase(Locale.ROOT);
        assertAll(
                () -> assertTrue(sql.contains("LEFT JOIN CANDIDATURA C")),
                () -> assertTrue(sql.contains(
                        "ON C.EMAILVOLONTARIO = U.EMAIL AND C.TIPOVOLONTARIO = U.TIPOUTENTE")),
                () -> assertTrue(sql.contains("COALESCE(SUM(C.PUNTIOTTENUTI), 0)")),
                () -> assertTrue(sql.contains("U.TIPOUTENTE = 'VOLONTARIO'")),
                () -> assertTrue(sql.contains("U.VISIBILITASCOREBOARD = TRUE")),
                () -> assertTrue(sql.contains(
                        "GROUP BY U.EMAIL, U.NOME, U.COGNOME")),
                () -> assertTrue(sql.contains(
                        "ORDER BY PUNTITOTALI DESC, U.COGNOME ASC, U.NOME ASC, U.EMAIL ASC")));
    }

    @Test
    @DisplayName("Una classifica senza righe restituisce una lista vuota")
    void recuperaClassificaGeneraleRestituisceListaVuota() {
        when(jdbcTemplate.query(
                anyString(),
                ArgumentMatchers.<RowMapper<VoceScoreboard>>any()))
                .thenReturn(List.of());

        assertEquals(List.of(), candidaturaDAO.recuperaClassificaGenerale());
    }

    @Test
    @DisplayName("L'aggiornamento dei punti mantiene il contratto del DAO")
    void aggiornaPuntiOttenutiDelegaAlJdbcTemplate() {
        when(jdbcTemplate.update(anyString(), any(Object[].class))).thenReturn(1);

        final int righeAggiornate = candidaturaDAO.aggiornaPuntiOttenuti(17L, 30);

        assertEquals(1, righeAggiornate);
        final ArgumentCaptor<String> sqlCaptor = ArgumentCaptor.forClass(String.class);
        final ArgumentCaptor<Object[]> parametriCaptor =
                ArgumentCaptor.forClass(Object[].class);
        verify(jdbcTemplate).update(sqlCaptor.capture(), parametriCaptor.capture());
        assertTrue(sqlCaptor.getValue().contains("UPDATE candidatura"));
        assertArrayEquals(new Object[] {30, 17L}, parametriCaptor.getValue());
    }
}
