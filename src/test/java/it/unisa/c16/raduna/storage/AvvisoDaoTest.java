package it.unisa.c16.raduna.storage;

import static org.junit.jupiter.api.Assertions.assertEquals;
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
class AvvisoDaoTest {

    private static final long ID_EMERGENZA = 7L;
    private static final String TITOLO = "Avviso di prova";
    private static final String TESTO = "Informazione di prova.";

    @Mock
    private JdbcTemplate jdbcTemplate;

    @InjectMocks
    private AvvisoDao avvisoDao;

    @Test
    @DisplayName("TC_RFGSI2_33: insert usa INSERT parametrizzata e restituisce le righe")
    void insertUsaSqlParametrizzatoEPropagaConteggio() {
        when(jdbcTemplate.update(
                anyString(), eq(TITOLO), eq(TESTO), eq(ID_EMERGENZA)))
                .thenReturn(1);

        assertEquals(1, avvisoDao.insert(TITOLO, TESTO, ID_EMERGENZA));

        final ArgumentCaptor<String> sqlCaptor = ArgumentCaptor.forClass(String.class);
        verify(jdbcTemplate).update(
                sqlCaptor.capture(), eq(TITOLO), eq(TESTO), eq(ID_EMERGENZA));
        final String sql = normalizzaSql(sqlCaptor.getValue());

        assertTrue(sql.contains("INSERT INTO AVVISO"));
        assertTrue(sql.contains("CURRENT_TIMESTAMP"));
        assertEquals(3, occurrences(sql, "?"));
        assertEquals(1, occurrences(sql, "INSERT INTO"));
        assertEquals(1, occurrences(sql, "CURRENT_TIMESTAMP"));
        assertTrue(!sql.contains(TITOLO.toUpperCase(Locale.ROOT)));
        assertTrue(!sql.contains(TESTO.toUpperCase(Locale.ROOT)));
        assertTrue(!sql.contains(Long.toString(ID_EMERGENZA)));
    }

    private String normalizzaSql(final String sql) {
        return sql.replaceAll("\\s+", " ").toUpperCase(Locale.ROOT);
    }

    private int occurrences(final String text, final String value) {
        return (text.length() - text.replace(value, "").length()) / value.length();
    }
}
