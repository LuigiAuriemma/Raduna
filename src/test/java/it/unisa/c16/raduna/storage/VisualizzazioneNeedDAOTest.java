package it.unisa.c16.raduna.storage;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import it.unisa.c16.raduna.model.Coordinate;
import it.unisa.c16.raduna.model.NeedConCoordinate;
import java.sql.ResultSet;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.ArgumentMatchers;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;

@ExtendWith(MockitoExtension.class)
class VisualizzazioneNeedDAOTest {

    private static final String EMAIL_VOLONTARIO = "volontario@example.invalid";
    private static final String CAP = "84091";

    @Mock
    private JdbcTemplate jdbcTemplate;

    @Mock
    private ResultSet resultSet;

    @Test
    @DisplayName("TC_RFGN1_07: la query seleziona solo Need aperti e mappa tutti i campi")
    void recuperaNeedApertiConCoordinate() throws Exception {
        when(resultSet.getLong("idNeed")).thenReturn(17L);
        when(resultSet.getString("nome")).thenReturn("Rimozione detriti");
        when(resultSet.getString("categoria")).thenReturn("Alluvione");
        when(resultSet.getInt("numeroVolontariAssegnati")).thenReturn(6);
        when(resultSet.getInt("numeroVolontariRichiesti")).thenReturn(15);
        when(resultSet.getDouble("latitudine")).thenReturn(40.0);
        when(resultSet.getDouble("longitudine")).thenReturn(15.0);
        when(jdbcTemplate.query(
                anyString(),
                ArgumentMatchers.<RowMapper<NeedConCoordinate>>any()))
                .thenAnswer(invocation -> {
                    final RowMapper<NeedConCoordinate> mapper = invocation.getArgument(1);
                    return List.of(mapper.mapRow(resultSet, 0));
                });

        final List<NeedConCoordinate> risultato =
                new NeedDao(jdbcTemplate).findOpenNeedsWithCoordinates();

        assertEquals(
                List.of(new NeedConCoordinate(
                        17L,
                        "Rimozione detriti",
                        "Alluvione",
                        6,
                        15,
                        new Coordinate(40.0, 15.0))),
                risultato);

        final ArgumentCaptor<String> sqlCaptor = ArgumentCaptor.forClass(String.class);
        verify(jdbcTemplate).query(
                sqlCaptor.capture(),
                ArgumentMatchers.<RowMapper<NeedConCoordinate>>any());
        final String sql = normalizza(sqlCaptor.getValue());
        assertTrue(sql.contains("JOIN EMERGENZA"));
        assertTrue(sql.contains("JOIN ZONA_CAP"));
        assertTrue(sql.contains("WHERE N.STATO = 'APERTO'"));
        assertFalse(sql.contains("LOCALITA"));
    }

    @Test
    @DisplayName("TC_RFGN1_10: una posizione di riferimento null restituisce Optional.empty")
    void posizioneRiferimentoNullRestituisceOptionalVuoto() throws Exception {
        when(resultSet.getString("posizioneRiferimento")).thenReturn(null);
        configuraRigaPosizione();

        assertEquals(
                Optional.empty(),
                new UtenteDao(jdbcTemplate)
                        .findReferencePositionByVolunteerEmail(EMAIL_VOLONTARIO));
    }

    @Test
    @DisplayName("TC_RFGN1_12: la posizione è letta solo per l'email del volontario")
    void recuperaPosizioneDelVolontario() throws Exception {
        final String posizione = "Via Roma 10, 84091 Battipaglia";
        when(resultSet.getString("posizioneRiferimento")).thenReturn(posizione);
        configuraRigaPosizione();

        assertEquals(
                Optional.of(posizione),
                new UtenteDao(jdbcTemplate)
                        .findReferencePositionByVolunteerEmail(EMAIL_VOLONTARIO));

        final ArgumentCaptor<String> sqlCaptor = ArgumentCaptor.forClass(String.class);
        verify(jdbcTemplate).query(
                sqlCaptor.capture(),
                ArgumentMatchers.<RowMapper<String>>any(),
                eq(EMAIL_VOLONTARIO));
        final String sql = normalizza(sqlCaptor.getValue());
        assertTrue(sql.contains("WHERE EMAIL = ?"));
        assertTrue(sql.contains("TIPOUTENTE = 'VOLONTARIO'"));
    }

    @Test
    @DisplayName("TC_RFGN1_08: le coordinate del CAP sono mappate correttamente")
    void recuperaCoordinateDelCap() throws Exception {
        when(resultSet.getDouble("latitudine")).thenReturn(40.0);
        when(resultSet.getDouble("longitudine")).thenReturn(15.0);
        when(jdbcTemplate.query(
                anyString(),
                ArgumentMatchers.<RowMapper<Coordinate>>any(),
                eq(CAP)))
                .thenAnswer(invocation -> {
                    final RowMapper<Coordinate> mapper = invocation.getArgument(1);
                    return List.of(mapper.mapRow(resultSet, 0));
                });

        assertEquals(
                Optional.of(new Coordinate(40.0, 15.0)),
                new ZonaCapDao(jdbcTemplate).findCoordinatesByCap(CAP));
    }

    @Test
    @DisplayName("TC_RFGN1_11: un CAP assente da zona_cap restituisce Optional.empty")
    void capAssenteRestituisceOptionalVuoto() {
        when(jdbcTemplate.query(
                anyString(),
                ArgumentMatchers.<RowMapper<Coordinate>>any(),
                any(Object[].class)))
                .thenReturn(List.of());

        assertEquals(
                Optional.empty(),
                new ZonaCapDao(jdbcTemplate).findCoordinatesByCap(CAP));
    }

    private void configuraRigaPosizione() {
        when(jdbcTemplate.query(
                anyString(),
                ArgumentMatchers.<RowMapper<String>>any(),
                eq(EMAIL_VOLONTARIO)))
                .thenAnswer(invocation -> {
                    final RowMapper<String> mapper = invocation.getArgument(1);
                    return Collections.singletonList(
                            mapper.mapRow(resultSet, 0));
                });
    }

    private String normalizza(final String sql) {
        return sql.replaceAll("\\s+", " ").toUpperCase(Locale.ROOT);
    }
}
