package it.unisa.c16.raduna.storage;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.verifyNoMoreInteractions;
import static org.mockito.Mockito.when;

import it.unisa.c16.raduna.model.DettaglioIncarico;
import it.unisa.c16.raduna.model.EmailAssegnazioneNotice;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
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
class NotificaAssegnazioneDAOTest {

    private static final long ID_CANDIDATURA = 17L;
    private static final long ID_NEED = 42L;

    @Mock
    private JdbcTemplate jdbcTemplate;

    @Mock
    private ResultSet resultSet;

    @InjectMocks
    private NotificaAssegnazioneDAO notificaAssegnazioneDAO;

    @Test
    @DisplayName("Mappa i dati dell'incarico e i mezzi richiesti in ordine")
    void recuperaDatiAssegnazioneConMezziRichiesti() throws SQLException {
        configuraRigaNotice();
        when(resultSet.getString("mezzo")).thenReturn("Pale", "Stivali");
        when(jdbcTemplate.query(
                ArgumentMatchers.contains("FROM candidatura c"),
                ArgumentMatchers.<RowMapper<EmailAssegnazioneNotice>>any(),
                any(Object[].class)))
                .thenAnswer(invocation -> {
                    final RowMapper<EmailAssegnazioneNotice> rowMapper =
                            invocation.getArgument(1);
                    return List.of(rowMapper.mapRow(resultSet, 0));
                });
        when(jdbcTemplate.query(
                ArgumentMatchers.contains("FROM need_mezzo_richiesto"),
                ArgumentMatchers.<RowMapper<String>>any(),
                any(Object[].class)))
                .thenAnswer(invocation -> {
                    final RowMapper<String> rowMapper = invocation.getArgument(1);
                    return List.of(
                            rowMapper.mapRow(resultSet, 0),
                            rowMapper.mapRow(resultSet, 1));
                });

        final Optional<EmailAssegnazioneNotice> risultato =
                notificaAssegnazioneDAO.findNoticeDataByCandidaturaId(ID_CANDIDATURA);

        assertTrue(risultato.isPresent());
        assertEquals(
                new EmailAssegnazioneNotice(
                        ID_CANDIDATURA,
                        ID_NEED,
                        "volontario@example.invalid",
                        "Luigi",
                        "Frana sulla Statale",
                        "SS 163 Amalfitana, km 32",
                        "84017",
                        "Positano",
                        List.of("Pale", "Stivali")),
                risultato.orElseThrow());

        final ArgumentCaptor<String> queryCaptor =
                ArgumentCaptor.forClass(String.class);
        final ArgumentCaptor<Object[]> parametriCaptor =
                ArgumentCaptor.forClass(Object[].class);
        verify(jdbcTemplate, times(2)).query(
                queryCaptor.capture(),
                ArgumentMatchers.<RowMapper<?>>any(),
                parametriCaptor.capture());
        final String queryDati = queryCaptor.getAllValues().get(0)
                .replaceAll("\\s+", " ")
                .toUpperCase(Locale.ROOT);
        assertTrue(queryDati.contains("JOIN UTENTE U"));
        assertTrue(queryDati.contains("JOIN NEED N"));
        assertTrue(queryDati.contains("LEFT JOIN ZONA_CAP Z"));
        assertTrue(queryDati.contains("C.TIPOVOLONTARIO = 'VOLONTARIO'"));
        assertTrue(queryDati.contains("LOWER(C.STATO) = 'ACCETTATA'"));
        assertTrue(queryDati.contains("C.IDCANDIDATURA = ?"));
        assertArrayEquals(new Object[] {ID_CANDIDATURA}, parametriCaptor.getAllValues().get(0));

        final String queryMezzi = queryCaptor.getAllValues().get(1)
                .replaceAll("\\s+", " ")
                .toUpperCase(Locale.ROOT);
        assertTrue(queryMezzi.contains("FROM NEED_MEZZO_RICHIESTO"));
        assertTrue(queryMezzi.contains("WHERE IDNEED = ?"));
        assertTrue(queryMezzi.contains("ORDER BY MEZZO ASC"));
        assertArrayEquals(new Object[] {ID_NEED}, parametriCaptor.getAllValues().get(1));
    }

    @Test
    @DisplayName("Gestisce un Need senza mezzi e una lista nulla nel record")
    void recuperaDatiAssegnazioneSenzaMezzi() throws SQLException {
        configuraRigaNotice();
        when(jdbcTemplate.query(
                ArgumentMatchers.contains("FROM candidatura c"),
                ArgumentMatchers.<RowMapper<EmailAssegnazioneNotice>>any(),
                any(Object[].class)))
                .thenAnswer(invocation -> {
                    final RowMapper<EmailAssegnazioneNotice> rowMapper =
                            invocation.getArgument(1);
                    return List.of(rowMapper.mapRow(resultSet, 0));
                });
        when(jdbcTemplate.query(
                ArgumentMatchers.contains("FROM need_mezzo_richiesto"),
                ArgumentMatchers.<RowMapper<String>>any(),
                any(Object[].class)))
                .thenReturn(List.of());

        final EmailAssegnazioneNotice notice =
                notificaAssegnazioneDAO
                        .findNoticeDataByCandidaturaId(ID_CANDIDATURA)
                        .orElseThrow();

        assertEquals(List.of(), notice.mezziRichiesti());
        final EmailAssegnazioneNotice noticeConListaNulla =
                new EmailAssegnazioneNotice(
                        ID_CANDIDATURA,
                        ID_NEED,
                        "volontario@example.invalid",
                        "Luigi",
                        "Frana sulla Statale",
                        "SS 163 Amalfitana, km 32",
                        "84017",
                        "Positano",
                        null);
        assertEquals(List.of(), noticeConListaNulla.mezziRichiesti());
        assertThrows(
                UnsupportedOperationException.class,
                () -> noticeConListaNulla.mezziRichiesti().add("Pale"));

        final List<String> mezziModificabili = new ArrayList<>(List.of("Pale"));
        final EmailAssegnazioneNotice noticeConListaCopia =
                new EmailAssegnazioneNotice(
                        ID_CANDIDATURA,
                        ID_NEED,
                        "volontario@example.invalid",
                        "Luigi",
                        "Frana sulla Statale",
                        "SS 163 Amalfitana, km 32",
                        "84017",
                        "Positano",
                        mezziModificabili);
        mezziModificabili.add("Stivali");
        assertEquals(List.of("Pale"), noticeConListaCopia.mezziRichiesti());
        assertThrows(
                UnsupportedOperationException.class,
                () -> noticeConListaCopia.mezziRichiesti().add("Stivali"));
    }

    @Test
    @DisplayName("Non cerca i mezzi se la candidatura accettata non è trovata")
    void restituisceVuotoQuandoLaCandidaturaNonEAccettata() {
        when(jdbcTemplate.query(
                ArgumentMatchers.contains("FROM candidatura c"),
                ArgumentMatchers.<RowMapper<EmailAssegnazioneNotice>>any(),
                any(Object[].class)))
                .thenReturn(List.of());

        final Optional<EmailAssegnazioneNotice> risultato =
                notificaAssegnazioneDAO.findNoticeDataByCandidaturaId(ID_CANDIDATURA);

        assertFalse(risultato.isPresent());
        verifyNoInteractions(resultSet);
        verify(jdbcTemplate).query(
                anyString(),
                ArgumentMatchers.<RowMapper<EmailAssegnazioneNotice>>any(),
                any(Object[].class));
    }

    @Test
    @DisplayName("Recupera l'incarico solo per il volontario assegnatario")
    void recuperaIncaricoConMezziEVerificaQueryDiOwnership() throws SQLException {
        configuraRigaDettaglio();
        when(resultSet.getString("mezzo")).thenReturn("Pale", "Stivali");
        when(jdbcTemplate.query(
                ArgumentMatchers.contains("FROM candidatura c"),
                ArgumentMatchers.<RowMapper<DettaglioIncarico>>any(),
                any(Object[].class)))
                .thenAnswer(invocation -> {
                    final RowMapper<DettaglioIncarico> rowMapper =
                            invocation.getArgument(1);
                    return List.of(rowMapper.mapRow(resultSet, 0));
                });
        when(jdbcTemplate.query(
                ArgumentMatchers.contains("FROM need_mezzo_richiesto"),
                ArgumentMatchers.<RowMapper<String>>any(),
                any(Object[].class)))
                .thenAnswer(invocation -> {
                    final RowMapper<String> rowMapper = invocation.getArgument(1);
                    return List.of(
                            rowMapper.mapRow(resultSet, 0),
                            rowMapper.mapRow(resultSet, 1));
                });

        final Optional<DettaglioIncarico> risultato =
                notificaAssegnazioneDAO.findIncaricoByCandidaturaIdAndVolontario(
                        ID_CANDIDATURA,
                        "volontario@example.invalid");

        assertEquals(
                Optional.of(new DettaglioIncarico(
                        ID_CANDIDATURA,
                        ID_NEED,
                        "Frana sulla Statale",
                        "Intervento per la messa in sicurezza della strada.",
                        "Elevata",
                        "SS 163 Amalfitana, km 32",
                        "84017",
                        "Positano",
                        List.of("Pale", "Stivali"))),
                risultato);

        final ArgumentCaptor<String> queryCaptor =
                ArgumentCaptor.forClass(String.class);
        final ArgumentCaptor<Object[]> parametriCaptor =
                ArgumentCaptor.forClass(Object[].class);
        verify(jdbcTemplate, times(2)).query(
                queryCaptor.capture(),
                ArgumentMatchers.<RowMapper<?>>any(),
                parametriCaptor.capture());
        final String queryIncarico = queryCaptor.getAllValues().get(0)
                .replaceAll("\\s+", " ")
                .toUpperCase(Locale.ROOT);
        assertTrue(queryIncarico.contains("C.IDCANDIDATURA = ?"));
        assertTrue(queryIncarico.contains("C.EMAILVOLONTARIO = ?"));
        assertTrue(queryIncarico.contains("C.TIPOVOLONTARIO = 'VOLONTARIO'"));
        assertTrue(queryIncarico.contains("LOWER(C.STATO) = 'ACCETTATA'"));
        assertArrayEquals(
                new Object[] {ID_CANDIDATURA, "volontario@example.invalid"},
                parametriCaptor.getAllValues().get(0));

        final String queryMezzi = queryCaptor.getAllValues().get(1)
                .replaceAll("\\s+", " ")
                .toUpperCase(Locale.ROOT);
        assertTrue(queryMezzi.contains("FROM NEED_MEZZO_RICHIESTO"));
        assertTrue(queryMezzi.contains("WHERE IDNEED = ?"));
        assertArrayEquals(new Object[] {ID_NEED}, parametriCaptor.getAllValues().get(1));
    }

    @Test
    @DisplayName("Non restituisce l'incarico se la candidatura non appartiene al volontario")
    void nonTrovaIncaricoDiUnAltroVolontario() {
        when(jdbcTemplate.query(
                ArgumentMatchers.contains("FROM candidatura c"),
                ArgumentMatchers.<RowMapper<DettaglioIncarico>>any(),
                any(Object[].class)))
                .thenReturn(List.of());

        final Optional<DettaglioIncarico> risultato =
                notificaAssegnazioneDAO.findIncaricoByCandidaturaIdAndVolontario(
                        ID_CANDIDATURA,
                        "altro-volontario@example.invalid");

        assertFalse(risultato.isPresent());
        verify(jdbcTemplate).query(
                ArgumentMatchers.contains("FROM candidatura c"),
                ArgumentMatchers.<RowMapper<DettaglioIncarico>>any(),
                any(Object[].class));
        verifyNoMoreInteractions(jdbcTemplate);
        verifyNoInteractions(resultSet);
    }

    @Test
    @DisplayName("Copia difensivamente i mezzi del dettaglio incarico")
    void dettaglioIncaricoCopiaLaListaDeiMezzi() {
        final DettaglioIncarico senzaMezzi = dettaglioIncarico(null);
        assertEquals(List.of(), senzaMezzi.mezziRichiesti());
        assertThrows(
                UnsupportedOperationException.class,
                () -> senzaMezzi.mezziRichiesti().add("Pale"));

        final List<String> mezziModificabili = new ArrayList<>(List.of("Pale"));
        final DettaglioIncarico conMezzi = dettaglioIncarico(mezziModificabili);
        mezziModificabili.add("Stivali");
        assertEquals(List.of("Pale"), conMezzi.mezziRichiesti());
        assertThrows(
                UnsupportedOperationException.class,
                () -> conMezzi.mezziRichiesti().add("Stivali"));
    }

    private void configuraRigaNotice() throws SQLException {
        when(resultSet.getLong("idCandidatura")).thenReturn(ID_CANDIDATURA);
        when(resultSet.getLong("idNeed")).thenReturn(ID_NEED);
        when(resultSet.getString("emailVolontario"))
                .thenReturn("volontario@example.invalid");
        when(resultSet.getString("nomeVolontario")).thenReturn("Luigi");
        when(resultSet.getString("nomeNeed")).thenReturn("Frana sulla Statale");
        when(resultSet.getString("indirizzoIntervento"))
                .thenReturn("SS 163 Amalfitana, km 32");
        when(resultSet.getString("cap")).thenReturn("84017");
        when(resultSet.getString("localita")).thenReturn("Positano");
    }

    private void configuraRigaDettaglio() throws SQLException {
        when(resultSet.getLong("idCandidatura")).thenReturn(ID_CANDIDATURA);
        when(resultSet.getLong("idNeed")).thenReturn(ID_NEED);
        when(resultSet.getString("nomeNeed")).thenReturn("Frana sulla Statale");
        when(resultSet.getString("descrizione"))
                .thenReturn("Intervento per la messa in sicurezza della strada.");
        when(resultSet.getString("gravita")).thenReturn("Elevata");
        when(resultSet.getString("indirizzoIntervento"))
                .thenReturn("SS 163 Amalfitana, km 32");
        when(resultSet.getString("cap")).thenReturn("84017");
        when(resultSet.getString("localita")).thenReturn("Positano");
    }

    private DettaglioIncarico dettaglioIncarico(final List<String> mezzi) {
        return new DettaglioIncarico(
                ID_CANDIDATURA,
                ID_NEED,
                "Frana sulla Statale",
                "Intervento per la messa in sicurezza della strada.",
                "Elevata",
                "SS 163 Amalfitana, km 32",
                "84017",
                "Positano",
                mezzi);
    }
}
