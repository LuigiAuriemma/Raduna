package it.unisa.c16.raduna.storage;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Locale;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.jdbc.core.JdbcTemplate;

@ExtendWith(MockitoExtension.class)
class CandidaturaInserimentoDAOTest {

    private static final long NEED_ID = 193L;
    private static final String EMAIL = "volontario@example.invalid";

    @Mock
    private JdbcTemplate jdbcTemplate;

    @InjectMocks
    private CandidaturaDAO candidaturaDAO;

    @Test
    @DisplayName("TC_RFGPA1_34: esistenza candidatura usa email e Need senza filtro di stato")
    void verificaCandidaturaUsaIdentificativiSenzaFiltroStato() {
        when(jdbcTemplate.queryForObject(
                anyString(), eq(Integer.class), eq(EMAIL), eq(NEED_ID)))
                .thenReturn(1);

        assertTrue(candidaturaDAO.esisteCandidaturaPerVolontarioENeed(EMAIL, NEED_ID));

        final ArgumentCaptor<String> sqlCaptor = ArgumentCaptor.forClass(String.class);
        verify(jdbcTemplate).queryForObject(
                sqlCaptor.capture(), eq(Integer.class), eq(EMAIL), eq(NEED_ID));
        final String sql = normalizzaSql(sqlCaptor.getValue());
        assertTrue(sql.contains("CANDIDATURA"));
        assertTrue(sql.contains("EMAILVOLONTARIO"));
        assertTrue(sql.contains("IDNEED"));
        assertFalse(sql.contains("STATO"));
    }

    @Test
    @DisplayName("TC_RFGPA1_35: esistenza è vera solo quando il conteggio è uno")
    void verificaCandidaturaRitornaVeroSoloPerUno() {
        when(jdbcTemplate.queryForObject(
                anyString(), eq(Integer.class), eq(EMAIL), eq(NEED_ID)))
                .thenReturn(0, 2);

        assertFalse(candidaturaDAO.esisteCandidaturaPerVolontarioENeed(EMAIL, NEED_ID));
        assertFalse(candidaturaDAO.esisteCandidaturaPerVolontarioENeed(EMAIL, NEED_ID));
    }

    @Test
    @DisplayName("TC_RFGPA1_36: inserimento usa INSERT SELECT condizionata e restituisce le righe")
    void registraSoloNeedCandidabileConInsertSelect() {
        when(jdbcTemplate.update(anyString(), eq(EMAIL), eq(NEED_ID))).thenReturn(1);

        assertEquals(
                1,
                candidaturaDAO.registraCandidaturaSeNeedCandidabile(EMAIL, NEED_ID));

        final ArgumentCaptor<String> sqlCaptor = ArgumentCaptor.forClass(String.class);
        verify(jdbcTemplate).update(sqlCaptor.capture(), eq(EMAIL), eq(NEED_ID));
        final String sql = normalizzaSql(sqlCaptor.getValue());
        assertTrue(sql.contains("INSERT INTO CANDIDATURA"));
        assertTrue(sql.contains("SELECT"));
        assertTrue(sql.contains("FROM NEED"));
        assertTrue(sql.contains("'IN ATTESA DI VALUTAZIONE'"));
        assertTrue(sql.contains("'VOLONTARIO'"));
        assertTrue(sql.matches(".* WHERE (N\\.)?IDNEED = \\?"
                + " AND (LOWER\\()?(N\\.)?STATO\\)? = 'APERTO'"
                + " AND (N\\.)?NUMEROVOLONTARIASSEGNATI < (N\\.)?NUMEROVOLONTARIRICHIESTI ?"));
        assertFalse(sql.contains("UPDATE NEED"));
        assertEquals(1, occurrences(sql, "INSERT INTO"));
    }

    @Test
    @DisplayName("TC_RFGPA1_37: inserimento senza Need candidabile restituisce zero")
    void inserimentoSenzaNeedCandidabileRestituisceZero() {
        when(jdbcTemplate.update(anyString(), eq(EMAIL), eq(NEED_ID))).thenReturn(0);

        assertEquals(
                0,
                candidaturaDAO.registraCandidaturaSeNeedCandidabile(EMAIL, NEED_ID));
    }

    private String normalizzaSql(final String sql) {
        return sql.replaceAll("\\s+", " ").toUpperCase(Locale.ROOT);
    }

    private int occurrences(final String text, final String value) {
        int count = 0;
        int index = text.indexOf(value);
        while (index >= 0) {
            count++;
            index = text.indexOf(value, index + value.length());
        }
        return count;
    }
}
