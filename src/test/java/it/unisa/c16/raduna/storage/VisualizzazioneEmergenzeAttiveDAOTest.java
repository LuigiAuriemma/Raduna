package it.unisa.c16.raduna.storage;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import it.unisa.c16.raduna.model.EmergenzaAttivaConNeed;
import it.unisa.c16.raduna.model.NeedAperto;
import java.sql.Date;
import java.sql.ResultSet;
import java.time.LocalDate;
import java.util.ArrayList;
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
import org.springframework.jdbc.core.ResultSetExtractor;

@ExtendWith(MockitoExtension.class)
class VisualizzazioneEmergenzeAttiveDAOTest {

    @Mock
    private JdbcTemplate jdbcTemplate;

    @Mock
    private ResultSet resultSet;

    @InjectMocks
    private VisualizzazioneEmergenzeAttiveDAO dao;

    @Test
    @DisplayName("Raggruppa i Need e mantiene le emergenze senza Need aperti")
    void raggruppaNeedEIncludeEmergenzaSenzaNeedAperti() throws Exception {
        configuraRigheConEmergenzeENeed();
        configuraQueryConExtractor();

        final List<EmergenzaAttivaConNeed> risultato =
                dao.findEmergenzeAttiveConNeedAperti();

        assertEquals(
                List.of(
                        new EmergenzaAttivaConNeed(
                                10L,
                                "Alluvione costiera",
                                "Costa",
                                LocalDate.of(2026, 12, 1),
                                "Alluvione",
                                "attiva",
                                List.of(
                                        need(
                                                101L,
                                                "Rimozione detriti",
                                                "Liberare la strada.",
                                                "Via del Porto 12",
                                                "84017",
                                                "Positano",
                                                "alta",
                                                4,
                                                2,
                                                "aperto"),
                                        need(
                                                102L,
                                                "Supporto logistico",
                                                "Distribuire i materiali.",
                                                "Via dei Pini 3",
                                                null,
                                                null,
                                                "media",
                                                5,
                                                1,
                                                "aperto"))),
                        new EmergenzaAttivaConNeed(
                                20L,
                                "Frana interna",
                                "Area collinare",
                                null,
                                "Frana",
                                "attiva",
                                List.of())),
                risultato);

        final ArgumentCaptor<String> sqlCaptor = ArgumentCaptor.forClass(String.class);
        verify(jdbcTemplate).query(
                sqlCaptor.capture(),
                ArgumentMatchers
                        .<ResultSetExtractor<List<EmergenzaAttivaConNeed>>>any());
        final String sql = sqlCaptor.getValue()
                .replaceAll("\\s+", " ")
                .toUpperCase(Locale.ROOT);
        assertTrue(sql.contains("LEFT JOIN NEED N"));
        assertTrue(sql.contains("LOWER(N.STATO) = 'APERTO'"));
        assertTrue(sql.contains("LEFT JOIN ZONA_CAP Z"));
        assertTrue(sql.contains("WHERE LOWER(E.STATO) = 'ATTIVA'"));
        assertTrue(sql.contains("ORDER BY E.IDEMERGENZA ASC, N.IDNEED ASC"));
        assertFalse(sql.contains("EMAILCREATORE"));
        assertFalse(sql.contains("TIPOCREATORE"));
    }

    @Test
    @DisplayName("Restituisce una lista vuota quando non ci sono emergenze attive")
    void restituisceListaVuotaQuandoNonCiSonoRighe() throws Exception {
        when(resultSet.next()).thenReturn(false);
        configuraQueryConExtractor();

        assertEquals(List.of(), dao.findEmergenzeAttiveConNeedAperti());
    }

    @Test
    @DisplayName("Copia difensivamente la lista di Need del record")
    void copiaDifensivamenteNeedAperti() {
        final EmergenzaAttivaConNeed senzaNeed = emergenza(null);
        assertEquals(List.of(), senzaNeed.needAperti());
        assertThrows(
                UnsupportedOperationException.class,
                () -> senzaNeed.needAperti().add(
                        need(101L, "Need", "Descrizione", "Via 1", "84017",
                                "Positano", "alta", 2, 1, "aperto")));

        final List<NeedAperto> needModificabili =
                new ArrayList<>(List.of(
                        need(101L, "Need", "Descrizione", "Via 1", "84017",
                                "Positano", "alta", 2, 1, "aperto")));
        final EmergenzaAttivaConNeed copia = emergenza(needModificabili);
        needModificabili.add(
                need(102L, "Altro Need", "Descrizione", "Via 2", null, null,
                        "media", 3, 0, "aperto"));

        assertEquals(1, copia.needAperti().size());
        assertThrows(
                UnsupportedOperationException.class,
                () -> copia.needAperti().add(
                        need(103L, "Need aggiuntivo", "Descrizione", "Via 3",
                                null, null, "bassa", 1, 0, "aperto")));
    }

    private void configuraRigheConEmergenzeENeed() throws Exception {
        when(resultSet.next()).thenReturn(true, true, true, false);
        when(resultSet.getLong("idEmergenza")).thenReturn(10L, 10L, 20L);
        when(resultSet.getDate("dataInizio"))
                .thenReturn(Date.valueOf("2026-12-01"))
                .thenReturn(null);
        when(resultSet.getString("nomeEmergenza"))
                .thenReturn("Alluvione costiera", "Frana interna");
        when(resultSet.getString("areaGeografica"))
                .thenReturn("Costa", "Area collinare");
        when(resultSet.getString("nomeCategoria")).thenReturn("Alluvione", "Frana");
        when(resultSet.getString("statoEmergenza")).thenReturn("attiva", "attiva");
        when(resultSet.getLong("idNeed")).thenReturn(101L, 102L, 0L);
        when(resultSet.wasNull()).thenReturn(false, false, true);
        when(resultSet.getString("nomeNeed"))
                .thenReturn("Rimozione detriti", "Supporto logistico");
        when(resultSet.getString("descrizione"))
                .thenReturn("Liberare la strada.", "Distribuire i materiali.");
        when(resultSet.getString("indirizzoIntervento"))
                .thenReturn("Via del Porto 12", "Via dei Pini 3");
        when(resultSet.getString("cap")).thenReturn("84017").thenReturn(null);
        when(resultSet.getString("localita")).thenReturn("Positano").thenReturn(null);
        when(resultSet.getString("gravita")).thenReturn("alta", "media");
        when(resultSet.getInt("numeroVolontariRichiesti")).thenReturn(4, 5);
        when(resultSet.getInt("numeroVolontariAssegnati")).thenReturn(2, 1);
        when(resultSet.getString("statoNeed")).thenReturn("aperto", "aperto");
    }

    private void configuraQueryConExtractor() throws Exception {
        when(jdbcTemplate.query(
                anyString(),
                ArgumentMatchers
                        .<ResultSetExtractor<List<EmergenzaAttivaConNeed>>>any()))
                .thenAnswer(invocation -> {
                    final ResultSetExtractor<List<EmergenzaAttivaConNeed>> extractor =
                            invocation.getArgument(1);
                    return extractor.extractData(resultSet);
                });
    }

    private EmergenzaAttivaConNeed emergenza(final List<NeedAperto> needAperti) {
        return new EmergenzaAttivaConNeed(
                10L,
                "Alluvione costiera",
                "Costa",
                LocalDate.of(2026, 12, 1),
                "Alluvione",
                "attiva",
                needAperti);
    }

    private NeedAperto need(
            final long idNeed,
            final String nome,
            final String descrizione,
            final String indirizzo,
            final String cap,
            final String localita,
            final String gravita,
            final int richiesti,
            final int assegnati,
            final String stato) {
        return new NeedAperto(
                idNeed,
                nome,
                descrizione,
                indirizzo,
                cap,
                localita,
                gravita,
                richiesti,
                assegnati,
                stato);
    }
}
