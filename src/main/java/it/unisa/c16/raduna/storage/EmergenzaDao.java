package it.unisa.c16.raduna.storage;

import it.unisa.c16.raduna.model.EmergenzaAttiva;
import it.unisa.c16.raduna.model.EmergenzaGestita;
import it.unisa.c16.raduna.model.DatiEmergenza;
import it.unisa.c16.raduna.model.MonitoraggioNeed;
import it.unisa.c16.raduna.model.NeedValutazione;
import it.unisa.c16.raduna.model.NeedPubblicato;
import java.sql.Date;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.ResultSetExtractor;
import org.springframework.stereotype.Repository;

@Repository
public class EmergenzaDao {

    private static final String FIND_MANAGED_BY_ID_SQL = """
            SELECT idEmergenza, nome, areaGeografica, dataInizio, dataChiusura,
                   nomeCategoria, stato
            FROM emergenza
            WHERE idEmergenza = ?
              AND emailCreatore = ?
              AND tipoCreatore = 'PUBBLICO_AMMINISTRATORE'
            """;
    private static final String FIND_MANAGED_BY_ID_FOR_UPDATE_SQL = """
            SELECT idEmergenza, nome, areaGeografica, dataInizio, dataChiusura,
                   nomeCategoria, stato
            FROM emergenza
            WHERE idEmergenza = ?
              AND emailCreatore = ?
              AND tipoCreatore = 'PUBBLICO_AMMINISTRATORE'
            FOR UPDATE
            """;
    private static final String UPDATE_ACTIVE_SQL = """
            UPDATE emergenza
            SET nome = ?, areaGeografica = ?, dataInizio = ?
            WHERE idEmergenza = ?
              AND emailCreatore = ?
              AND tipoCreatore = 'PUBBLICO_AMMINISTRATORE'
              AND stato = 'attiva'
            """;
    private static final String CLOSE_ACTIVE_WITH_CLOSED_NEEDS_SQL = """
            UPDATE emergenza e
            SET e.stato = 'chiusa', e.dataChiusura = CURRENT_DATE
            WHERE e.idEmergenza = ?
              AND e.emailCreatore = ?
              AND e.tipoCreatore = 'PUBBLICO_AMMINISTRATORE'
              AND e.stato = 'attiva'
              AND NOT EXISTS (
                  SELECT 1
                  FROM need n
                  WHERE n.idEmergenza = e.idEmergenza
                    AND n.stato <> 'chiuso'
              )
            """;
    private static final String FIND_MONITORAGGIO_NEEDS_SQL = """
            SELECT n.idNeed, n.nome, n.numeroVolontariRichiesti,
                   n.numeroVolontariAssegnati, n.stato,
                   COUNT(CASE
                       WHEN c.dataOraCheckIn IS NOT NULL
                           AND c.dataOraCheckOut IS NULL
                       THEN c.idCandidatura
                   END) AS numeroVolontariPresenti
            FROM emergenza e
            JOIN need n ON n.idEmergenza = e.idEmergenza
            LEFT JOIN candidatura c ON c.idNeed = n.idNeed
            WHERE e.idEmergenza = ?
              AND e.emailCreatore = ?
              AND e.tipoCreatore = 'PUBBLICO_AMMINISTRATORE'
              AND e.stato = 'attiva'
            GROUP BY n.idNeed, n.nome, n.numeroVolontariRichiesti,
                     n.numeroVolontariAssegnati, n.stato
            ORDER BY n.idNeed ASC
            """;
    private static final String FIND_ASSESSMENT_NEEDS_SQL = """
            SELECT n.idNeed, n.nome, n.numeroVolontariRichiesti,
                   n.numeroVolontariAssegnati, n.stato
            FROM emergenza e
            JOIN need n ON n.idEmergenza = e.idEmergenza
            WHERE e.idEmergenza = ?
              AND e.emailCreatore = ?
              AND e.tipoCreatore = 'PUBBLICO_AMMINISTRATORE'
              AND e.stato = 'chiusa'
            ORDER BY n.idNeed ASC
            """;
    private static final String COUNT_EMPLOYED_VOLUNTEERS_SQL = """
            SELECT COUNT(DISTINCT c.emailVolontario)
            FROM emergenza e
            JOIN need n ON n.idEmergenza = e.idEmergenza
            JOIN candidatura c ON c.idNeed = n.idNeed
            WHERE e.idEmergenza = ?
              AND e.emailCreatore = ?
              AND e.tipoCreatore = 'PUBBLICO_AMMINISTRATORE'
              AND e.stato = 'chiusa'
              AND c.dataOraCheckIn IS NOT NULL
            """;
    private static final String FIND_MANAGED_WITH_NEEDS_BY_ADMIN_EMAIL_SQL = """
            SELECT e.idEmergenza, e.nome AS nomeEmergenza, e.areaGeografica,
                   e.dataInizio, e.dataChiusura, e.nomeCategoria,
                   e.stato AS statoEmergenza, n.idNeed, n.nome AS nomeNeed,
                   n.indirizzoIntervento, n.gravita,
                   n.numeroVolontariRichiesti, n.numeroVolontariAssegnati,
                   n.stato AS statoNeed
            FROM emergenza e
            LEFT JOIN need n ON n.idEmergenza = e.idEmergenza
            WHERE e.emailCreatore = ?
              AND e.tipoCreatore = 'PUBBLICO_AMMINISTRATORE'
            ORDER BY e.idEmergenza ASC, n.idNeed ASC
            """;
    private static final String FIND_ACTIVE_BY_ADMIN_EMAIL_SQL = """
            SELECT idEmergenza, nome
            FROM emergenza
            WHERE emailCreatore = ?
              AND tipoCreatore = 'PUBBLICO_AMMINISTRATORE'
              AND stato = 'attiva'
            ORDER BY idEmergenza ASC
            """;
    private static final String FIND_ACTIVE_BY_ID_AND_ADMIN_EMAIL_SQL = """
            SELECT idEmergenza, nome
            FROM emergenza
            WHERE idEmergenza = ?
              AND emailCreatore = ?
              AND tipoCreatore = 'PUBBLICO_AMMINISTRATORE'
              AND stato = 'attiva'
            """;
    private static final String FIND_ACTIVE_BY_ID_AND_ADMIN_EMAIL_FOR_UPDATE_SQL = """
            SELECT idEmergenza, nome
            FROM emergenza
            WHERE idEmergenza = ?
              AND emailCreatore = ?
              AND tipoCreatore = 'PUBBLICO_AMMINISTRATORE'
              AND stato = 'attiva'
            FOR UPDATE
            """;
    private static final String INSERT_SQL = """
            INSERT INTO emergenza
                (nome, areaGeografica, dataInizio, dataChiusura, stato,
                 nomeCategoria, emailCreatore)
            VALUES (?, ?, ?, NULL, 'attiva', ?, ?)
            """;

    private final JdbcTemplate jdbcTemplate;

    public EmergenzaDao(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public Optional<DatiEmergenza> findManagedByIdAndAdminEmail(
            final long idEmergenza,
            final String emailAmministratore) {
        return jdbcTemplate.query(
                        FIND_MANAGED_BY_ID_SQL,
                        (resultSet, rowNumber) -> toDatiEmergenza(resultSet),
                        idEmergenza,
                        emailAmministratore)
                .stream()
                .findFirst();
    }

    public Optional<DatiEmergenza> findManagedByIdAndAdminEmailForUpdate(
            final long idEmergenza,
            final String emailAmministratore) {
        return jdbcTemplate.query(
                        FIND_MANAGED_BY_ID_FOR_UPDATE_SQL,
                        (resultSet, rowNumber) -> toDatiEmergenza(resultSet),
                        idEmergenza,
                        emailAmministratore)
                .stream()
                .findFirst();
    }

    private DatiEmergenza toDatiEmergenza(final ResultSet resultSet)
            throws SQLException {
        final Date dataInizioSql = resultSet.getDate("dataInizio");
        final Date dataChiusuraSql = resultSet.getDate("dataChiusura");
        return new DatiEmergenza(
                resultSet.getLong("idEmergenza"),
                resultSet.getString("nome"),
                resultSet.getString("areaGeografica"),
                dataInizioSql == null ? null : dataInizioSql.toLocalDate(),
                dataChiusuraSql == null ? null : dataChiusuraSql.toLocalDate(),
                resultSet.getString("nomeCategoria"),
                resultSet.getString("stato"));
    }

    public int updateActive(
            final long idEmergenza,
            final String emailAmministratore,
            final String nome,
            final String areaGeografica,
            final LocalDate dataInizio) {
        return jdbcTemplate.update(
                UPDATE_ACTIVE_SQL,
                nome,
                areaGeografica,
                dataInizio,
                idEmergenza,
                emailAmministratore);
    }

    public int closeActiveIfNeedsClosed(
            final long idEmergenza,
            final String emailAmministratore) {
        return jdbcTemplate.update(
                CLOSE_ACTIVE_WITH_CLOSED_NEEDS_SQL,
                idEmergenza,
                emailAmministratore);
    }

    public List<MonitoraggioNeed> findMonitoraggioNeeds(
            final long idEmergenza,
            final String emailAmministratore) {
        return jdbcTemplate.query(
                FIND_MONITORAGGIO_NEEDS_SQL,
                (resultSet, rowNumber) -> new MonitoraggioNeed(
                        resultSet.getLong("idNeed"),
                        resultSet.getString("nome"),
                        resultSet.getInt("numeroVolontariRichiesti"),
                        resultSet.getInt("numeroVolontariAssegnati"),
                        resultSet.getInt("numeroVolontariPresenti"),
                        resultSet.getString("stato")),
                idEmergenza,
                emailAmministratore);
    }

    public List<NeedValutazione> findNeedsForAssessment(
            final long idEmergenza,
            final String emailAmministratore) {
        return jdbcTemplate.query(
                FIND_ASSESSMENT_NEEDS_SQL,
                (resultSet, rowNumber) -> {
                    final int richiesti =
                            resultSet.getInt("numeroVolontariRichiesti");
                    final int assegnati =
                            resultSet.getInt("numeroVolontariAssegnati");
                    final int copertura = Math.round(
                            assegnati * 100.0f / richiesti);
                    return new NeedValutazione(
                            resultSet.getLong("idNeed"),
                            resultSet.getString("nome"),
                            richiesti,
                            assegnati,
                            copertura,
                            resultSet.getString("stato"));
                },
                idEmergenza,
                emailAmministratore);
    }

    public int countEmployedVolunteers(
            final long idEmergenza,
            final String emailAmministratore) {
        final Integer count = jdbcTemplate.queryForObject(
                COUNT_EMPLOYED_VOLUNTEERS_SQL,
                Integer.class,
                idEmergenza,
                emailAmministratore);
        return count == null ? 0 : count;
    }

    public List<EmergenzaGestita> findManagedWithNeedsByAdminEmail(
            final String emailAmministratore) {
        final ResultSetExtractor<List<EmergenzaGestita>> resultSetExtractor =
                this::extractManagedEmergencies;
        return jdbcTemplate.query(
                FIND_MANAGED_WITH_NEEDS_BY_ADMIN_EMAIL_SQL,
                resultSetExtractor,
                emailAmministratore);
    }

    private List<EmergenzaGestita> extractManagedEmergencies(final ResultSet resultSet)
            throws SQLException {
        final Map<Long, EmergenzaAccumulator> emergenze = new LinkedHashMap<>();
        while (resultSet.next()) {
            final long idEmergenza = resultSet.getLong("idEmergenza");
            EmergenzaAccumulator emergenza = emergenze.get(idEmergenza);
            if (emergenza == null) {
                final Date dataInizioSql = resultSet.getDate("dataInizio");
                final Date dataChiusuraSql = resultSet.getDate("dataChiusura");
                emergenza = new EmergenzaAccumulator(
                        idEmergenza,
                        resultSet.getString("nomeEmergenza"),
                        resultSet.getString("areaGeografica"),
                        dataInizioSql == null ? null : dataInizioSql.toLocalDate(),
                        dataChiusuraSql == null ? null : dataChiusuraSql.toLocalDate(),
                        resultSet.getString("nomeCategoria"),
                        resultSet.getString("statoEmergenza"));
                emergenze.put(idEmergenza, emergenza);
            }

            final long idNeed = resultSet.getLong("idNeed");
            if (!resultSet.wasNull()) {
                emergenza.aggiungiNeed(new NeedPubblicato(
                        idNeed,
                        resultSet.getString("nomeNeed"),
                        resultSet.getString("nomeEmergenza"),
                        resultSet.getString("indirizzoIntervento"),
                        resultSet.getString("gravita"),
                        resultSet.getInt("numeroVolontariRichiesti"),
                        resultSet.getInt("numeroVolontariAssegnati"),
                        resultSet.getString("statoNeed")));
            }
        }
        return emergenze.values().stream()
                .map(EmergenzaAccumulator::toEmergenzaGestita)
                .toList();
    }

    public List<EmergenzaAttiva> findActiveByAdminEmail(final String emailAmministratore) {
        return jdbcTemplate.query(
                FIND_ACTIVE_BY_ADMIN_EMAIL_SQL,
                (resultSet, rowNumber) -> new EmergenzaAttiva(
                        resultSet.getLong("idEmergenza"),
                        resultSet.getString("nome")),
                emailAmministratore);
    }

    public Optional<EmergenzaAttiva> findActiveByIdAndAdminEmail(
            final long idEmergenza,
            final String emailAmministratore) {
        return jdbcTemplate.query(
                        FIND_ACTIVE_BY_ID_AND_ADMIN_EMAIL_SQL,
                        (resultSet, rowNumber) -> new EmergenzaAttiva(
                                resultSet.getLong("idEmergenza"),
                                resultSet.getString("nome")),
                        idEmergenza,
                        emailAmministratore)
                .stream()
                .findFirst();
    }

    public Optional<EmergenzaAttiva> findActiveByIdAndAdminEmailForUpdate(
            final long idEmergenza,
            final String emailAmministratore) {
        return jdbcTemplate.query(
                        FIND_ACTIVE_BY_ID_AND_ADMIN_EMAIL_FOR_UPDATE_SQL,
                        (resultSet, rowNumber) -> new EmergenzaAttiva(
                                resultSet.getLong("idEmergenza"),
                                resultSet.getString("nome")),
                        idEmergenza,
                        emailAmministratore)
                .stream()
                .findFirst();
    }

    private static final class EmergenzaAccumulator {

        private final long idEmergenza;
        private final String nome;
        private final String areaGeografica;
        private final LocalDate dataInizio;
        private final LocalDate dataChiusura;
        private final String nomeCategoria;
        private final String stato;
        private final List<NeedPubblicato> needs = new ArrayList<>();

        private EmergenzaAccumulator(
                final long idEmergenza,
                final String nome,
                final String areaGeografica,
                final LocalDate dataInizio,
                final LocalDate dataChiusura,
                final String nomeCategoria,
                final String stato) {
            this.idEmergenza = idEmergenza;
            this.nome = nome;
            this.areaGeografica = areaGeografica;
            this.dataInizio = dataInizio;
            this.dataChiusura = dataChiusura;
            this.nomeCategoria = nomeCategoria;
            this.stato = stato;
        }

        private void aggiungiNeed(final NeedPubblicato need) {
            needs.add(need);
        }

        private EmergenzaGestita toEmergenzaGestita() {
            return new EmergenzaGestita(
                    idEmergenza,
                    nome,
                    areaGeografica,
                    dataInizio,
                    dataChiusura,
                    nomeCategoria,
                    stato,
                    needs);
        }
    }

    public void insert(
            String nome,
            String areaGeografica,
            LocalDate dataInizio,
            String nomeCategoria,
            String emailCreatore) {
        jdbcTemplate.update(
                INSERT_SQL,
                nome,
                areaGeografica,
                dataInizio,
                nomeCategoria,
                emailCreatore);
    }
}
