package it.unisa.c16.raduna.storage;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import it.unisa.c16.raduna.model.AvvisoPubblicato;
import java.sql.ResultSet;
import java.sql.Timestamp;
import java.time.LocalDateTime;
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
class AvvisoLetturaDAOTest {

    @Mock
    private JdbcTemplate jdbcTemplate;

    @Mock
    private ResultSet resultSet;

    @InjectMocks
    private AvvisoDao avvisoDao;

    @Test
    @DisplayName("TC_RFGSI3_17: esegue una query su avviso con emergenze attive")
    void queryLeggeAvvisiDalleEmergenzeAttive() {
        final String sql = recuperaSql();

        assertTrue(sql.contains("FROM AVVISO A"));
        assertTrue(sql.contains("JOIN EMERGENZA E"));
        assertTrue(sql.contains("WHERE LOWER(E.STATO) = 'ATTIVA'"));
    }

    @Test
    @DisplayName("TC_RFGSI3_18: ordina per data e id avviso decrescenti")
    void queryOrdinaPerDataEIdDecrescenti() {
        final String sql = recuperaSql();

        assertTrue(sql.contains(
                "ORDER BY A.DATAPUBBLICAZIONE DESC, A.IDAVVISO DESC"));
    }

    @Test
    @DisplayName("TC_RFGSI3_19: utente è left join senza selezionare dati personali")
    void queryUsaLeftJoinUtenteESelezionaSoloDatiPubblici() {
        final String sql = recuperaSql();
        final int fromIndex = sql.indexOf(" FROM ");
        final String colonne = sql.substring(0, fromIndex);

        assertTrue(sql.contains("LEFT JOIN UTENTE CREATORE"));
        assertFalse(colonne.contains("EMAIL"));
        assertFalse(colonne.contains("COGNOME"));
        assertFalse(colonne.contains("PASSWORD"));
        assertFalse(colonne.contains("RECAPIT"));
        assertEquals(
                "NOMEENTESOTTOSCRITTORE AS NOMEENTE",
                colonne.substring(colonne.indexOf("CREATORE.")
                        + "CREATORE.".length()));
        assertEquals(colonne.indexOf("CREATORE."), colonne.lastIndexOf("CREATORE."));
    }

    @Test
    @DisplayName("TC_RFGSI3_20: query non usa tabelle candidatura o need")
    void queryNonUsaTabelleCandidaturaONeed() {
        final String sql = recuperaSql();

        assertFalse(sql.contains(" CANDIDATURA"));
        assertFalse(sql.contains(" NEED "));
    }

    @Test
    @DisplayName("TC_RFGSI3_21: RowMapper converte tutti i campi e accetta ente null")
    void rowMapperConverteTuttiICampiEAccettaEnteNull() throws Exception {
        final LocalDateTime data = LocalDateTime.of(2026, 12, 4, 13, 45);
        when(resultSet.getString("titolo"))
                .thenReturn("Avviso fittizio", "Avviso fittizio");
        when(resultSet.getString("testo"))
                .thenReturn("Testo fittizio", "Testo fittizio");
        when(resultSet.getTimestamp("dataPubblicazione"))
                .thenReturn(Timestamp.valueOf(data));
        when(resultSet.getString("nomeEmergenza"))
                .thenReturn("Emergenza fittizia", "Emergenza fittizia");
        when(resultSet.getString("nomeCategoria"))
                .thenReturn("Categoria fittizia", "Categoria fittizia");
        when(resultSet.getString("nomeEnte"))
                .thenReturn("Ente fittizio", (String) null);
        when(jdbcTemplate.query(
                anyString(),
                ArgumentMatchers.<RowMapper<AvvisoPubblicato>>any()))
                .thenAnswer(invocation -> {
                    final RowMapper<AvvisoPubblicato> rowMapper =
                            invocation.getArgument(1);
                    return List.of(
                            rowMapper.mapRow(resultSet, 0),
                            rowMapper.mapRow(resultSet, 1));
                });

        assertEquals(
                List.of(
                        new AvvisoPubblicato(
                                "Avviso fittizio",
                                "Testo fittizio",
                                data,
                                "Emergenza fittizia",
                                "Categoria fittizia",
                                "Ente fittizio"),
                        new AvvisoPubblicato(
                                "Avviso fittizio",
                                "Testo fittizio",
                                data,
                                "Emergenza fittizia",
                                "Categoria fittizia",
                                null)),
                avvisoDao.findByEmergenzeAttive());

        verify(jdbcTemplate).query(
                anyString(),
                ArgumentMatchers.<RowMapper<AvvisoPubblicato>>any());
    }

    private String recuperaSql() {
        when(jdbcTemplate.query(
                anyString(),
                ArgumentMatchers.<RowMapper<AvvisoPubblicato>>any()))
                .thenReturn(List.of());

        avvisoDao.findByEmergenzeAttive();

        final ArgumentCaptor<String> sqlCaptor = ArgumentCaptor.forClass(String.class);
        verify(jdbcTemplate).query(
                sqlCaptor.capture(),
                ArgumentMatchers.<RowMapper<AvvisoPubblicato>>any());
        return sqlCaptor.getValue()
                .replaceAll("\\s+", " ")
                .toUpperCase(Locale.ROOT);
    }
}
