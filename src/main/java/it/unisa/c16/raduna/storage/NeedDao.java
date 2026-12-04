package it.unisa.c16.raduna.storage;

import it.unisa.c16.raduna.model.CoperturaNeed;
import it.unisa.c16.raduna.model.Coordinate;
import it.unisa.c16.raduna.model.DettaglioNeed;
import it.unisa.c16.raduna.model.NeedDaModificare;
import it.unisa.c16.raduna.model.NeedChatbot;
import it.unisa.c16.raduna.model.NeedConCoordinate;
import it.unisa.c16.raduna.model.NeedDaPubblicare;
import it.unisa.c16.raduna.model.NeedOpzioneChatbot;
import it.unisa.c16.raduna.model.NeedPubblicato;
import java.sql.Statement;
import java.util.List;
import java.util.Optional;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.PreparedStatementCreator;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

@Repository
public class NeedDao {

    private static final String INSERT_NEED_SQL = """
            INSERT INTO need
                (nome, descrizione, indirizzoIntervento, cap, gravita,
                 numeroVolontariRichiesti, numeroVolontariAssegnati, stato, idEmergenza)
            VALUES (?, ?, ?, ?, ?, ?, 0, 'aperto', ?)
            """;
    private static final String INSERT_COMPETENZA_SQL = """
            INSERT INTO need_competenza_richiesta (idNeed, competenza)
            VALUES (?, ?)
            """;
    private static final String INSERT_MEZZO_SQL = """
            INSERT INTO need_mezzo_richiesto (idNeed, mezzo)
            VALUES (?, ?)
            """;
    private static final String FIND_PUBLISHED_FOR_CLOSURE_SQL = """
            SELECT n.idNeed, n.nome, e.nome AS nomeEmergenza,
                   n.indirizzoIntervento, n.gravita,
                   n.numeroVolontariRichiesti, n.numeroVolontariAssegnati, n.stato
            FROM need n
            JOIN emergenza e ON e.idEmergenza = n.idEmergenza
            WHERE n.idNeed = ?
              AND e.emailCreatore = ?
              AND e.tipoCreatore = 'PUBBLICO_AMMINISTRATORE'
            FOR UPDATE
            """;
    private static final String FIND_NEED_FOR_MODIFICATION_SQL = """
            SELECT n.idNeed, e.nome AS nomeEmergenza, n.nome,
                   n.indirizzoIntervento, n.cap, n.descrizione, n.gravita,
                   n.numeroVolontariRichiesti, n.numeroVolontariAssegnati, n.stato
            FROM need n
            JOIN emergenza e ON e.idEmergenza = n.idEmergenza
            WHERE n.idNeed = ?
              AND e.emailCreatore = ?
              AND e.tipoCreatore = 'PUBBLICO_AMMINISTRATORE'
              AND n.stato IN ('aperto', 'coperto')
            """;
    private static final String FIND_NEED_FOR_MODIFICATION_FOR_UPDATE_SQL =
            FIND_NEED_FOR_MODIFICATION_SQL + " FOR UPDATE";
    private static final String UPDATE_NEED_FOR_ADMIN_SQL = """
            UPDATE need n
            JOIN emergenza e ON e.idEmergenza = n.idEmergenza
            SET n.nome = ?, n.indirizzoIntervento = ?, n.cap = ?,
                n.descrizione = ?, n.gravita = ?,
                n.numeroVolontariRichiesti = ?, n.stato = ?
            WHERE n.idNeed = ?
              AND e.emailCreatore = ?
              AND e.tipoCreatore = 'PUBBLICO_AMMINISTRATORE'
              AND n.stato IN ('aperto', 'coperto')
            """;
    private static final String DELETE_REQUIRED_COMPETENCIES_SQL = """
            DELETE FROM need_competenza_richiesta
            WHERE idNeed = ?
            """;
    private static final String DELETE_REQUIRED_MEANS_SQL = """
            DELETE FROM need_mezzo_richiesto
            WHERE idNeed = ?
            """;
    private static final String CLOSE_NEED_SQL = """
            UPDATE need n
            JOIN emergenza e ON e.idEmergenza = n.idEmergenza
            SET n.stato = 'chiuso'
            WHERE n.idNeed = ?
              AND e.emailCreatore = ?
              AND e.tipoCreatore = 'PUBBLICO_AMMINISTRATORE'
              AND n.stato IN ('aperto', 'coperto')
            """;
    private static final String FIND_PUBLISHED_BY_ADMIN_EMAIL_SQL = """
            SELECT n.idNeed, n.nome, e.nome AS nomeEmergenza,
                   n.indirizzoIntervento, n.gravita,
                   n.numeroVolontariRichiesti, n.numeroVolontariAssegnati, n.stato
            FROM need n
            JOIN emergenza e ON e.idEmergenza = n.idEmergenza
            WHERE e.emailCreatore = ?
              AND e.tipoCreatore = 'PUBBLICO_AMMINISTRATORE'
            ORDER BY n.idNeed ASC
            """;
    private static final String COUNT_NON_CLOSED_BY_EMERGENCY_SQL = """
            SELECT COUNT(*)
            FROM need
            WHERE idEmergenza = ?
              AND stato <> 'chiuso'
            """;
    private static final String FIND_COVERAGE_BY_NEED_ID_SQL = """
            SELECT idNeed, numeroVolontariAssegnati, numeroVolontariRichiesti, stato
            FROM need
            WHERE idNeed = ?
            """;
    private static final String FIND_STATE_BY_ID_FOR_UPDATE_SQL = """
            SELECT stato
            FROM need
            WHERE idNeed = ?
            FOR UPDATE
            """;
    private static final String FIND_COVERAGE_BY_ADMIN_EMAIL_SQL = """
            SELECT n.idNeed, n.numeroVolontariAssegnati,
                   n.numeroVolontariRichiesti, n.stato
            FROM need n
            JOIN emergenza e ON e.idEmergenza = n.idEmergenza
            WHERE e.emailCreatore = ?
              AND e.tipoCreatore = 'PUBBLICO_AMMINISTRATORE'
            ORDER BY n.idNeed ASC
            """;
    private static final String FIND_OPEN_NEEDS_WITH_COORDINATES_SQL = """
            SELECT n.idNeed, n.nome, e.nomeCategoria AS categoria,
                   n.numeroVolontariAssegnati, n.numeroVolontariRichiesti,
                   z.latitudine, z.longitudine
            FROM need n
            JOIN emergenza e ON e.idEmergenza = n.idEmergenza
            JOIN zona_cap z ON z.cap = n.cap
            WHERE n.stato = 'aperto'
            """;
    private static final String FIND_NEEDS_FOR_CHATBOT_SQL = """
            SELECT n.idNeed, n.nome
            FROM need n
            WHERE n.stato = 'aperto'
               OR (n.stato = 'coperto' AND EXISTS (
                    SELECT 1
                    FROM candidatura c
                    WHERE c.idNeed = n.idNeed
                      AND c.emailVolontario = ?
                      AND c.tipoVolontario = 'VOLONTARIO'
                      AND LOWER(c.stato) = 'accettata'
               ))
            ORDER BY n.nome ASC, n.idNeed ASC
            """;
    private static final String FIND_NEED_FOR_CHATBOT_SQL = """
            SELECT n.idNeed, n.nome, n.descrizione, n.indirizzoIntervento,
                   n.cap, n.gravita, e.nomeCategoria AS categoria
            FROM need n
            JOIN emergenza e ON e.idEmergenza = n.idEmergenza
            WHERE n.idNeed = ?
              AND (n.stato = 'aperto'
                   OR (n.stato = 'coperto' AND EXISTS (
                        SELECT 1
                        FROM candidatura c
                        WHERE c.idNeed = n.idNeed
                          AND c.emailVolontario = ?
                          AND c.tipoVolontario = 'VOLONTARIO'
                          AND LOWER(c.stato) = 'accettata'
                   )))
            """;
    private static final String FIND_DETAILS_BY_ID_SQL = """
            SELECT n.idNeed, n.nome, e.nome AS nomeEmergenza,
                   e.nomeCategoria AS categoriaEmergenza, n.indirizzoIntervento,
                   n.descrizione, n.gravita, n.numeroVolontariRichiesti,
                   n.numeroVolontariAssegnati, n.stato
            FROM need n
            JOIN emergenza e ON e.idEmergenza = n.idEmergenza
            WHERE n.idNeed = ?
            """;
    private static final String FIND_REQUIRED_COMPETENCIES_SQL = """
            SELECT competenza
            FROM need_competenza_richiesta
            WHERE idNeed = ?
            ORDER BY competenza ASC
            """;
    private static final String FIND_REQUIRED_MEANS_SQL = """
            SELECT mezzo
            FROM need_mezzo_richiesto
            WHERE idNeed = ?
            ORDER BY mezzo ASC
            """;
    private static final String INCREMENT_ASSIGNED_VOLUNTEERS_SQL = """
            UPDATE need
            SET stato = CASE
                    WHEN numeroVolontariAssegnati + 1 = numeroVolontariRichiesti
                    THEN 'coperto'
                    ELSE 'aperto'
                END,
                numeroVolontariAssegnati = numeroVolontariAssegnati + 1
            WHERE idNeed = ?
              AND stato = 'aperto'
              AND numeroVolontariAssegnati < numeroVolontariRichiesti
            """;
    private static final String DECREMENT_ASSIGNED_VOLUNTEERS_SQL = """
            UPDATE need
            SET stato = 'aperto',
                numeroVolontariAssegnati = numeroVolontariAssegnati - 1
            WHERE idNeed = ?
              AND numeroVolontariAssegnati > 0
              AND stato IN ('aperto', 'coperto')
            """;

    private final JdbcTemplate jdbcTemplate;

    public NeedDao(final JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public long insertPublished(final NeedDaPubblicare need) {
        KeyHolder keyHolder = new GeneratedKeyHolder();
        PreparedStatementCreator statementCreator = connection -> {
            var statement = connection.prepareStatement(
                    INSERT_NEED_SQL, Statement.RETURN_GENERATED_KEYS);
            statement.setString(1, need.nome());
            statement.setString(2, need.descrizione());
            statement.setString(3, need.indirizzoIntervento());
            statement.setString(4, need.cap());
            statement.setString(5, need.gravita());
            statement.setInt(6, need.numeroVolontariRichiesti());
            statement.setLong(7, need.idEmergenza());
            return statement;
        };
        jdbcTemplate.update(statementCreator, keyHolder);
        Number generatedId = keyHolder.getKey();
        if (generatedId == null) {
            throw new IllegalStateException("Il database non ha restituito l'ID del Need.");
        }

        long idNeed = generatedId.longValue();
        insertCompetencies(idNeed, need.competenzeRichieste());
        insertMeans(idNeed, need.mezziRichiesti());
        return idNeed;
    }

    private void insertCompetencies(final long idNeed, final List<String> competencies) {
        jdbcTemplate.batchUpdate(
                INSERT_COMPETENZA_SQL,
                competencies,
                competencies.size(),
                (statement, competency) -> {
                    statement.setLong(1, idNeed);
                    statement.setString(2, competency);
                });
    }

    private void insertMeans(final long idNeed, final List<String> means) {
        if (means.isEmpty()) {
            return;
        }
        jdbcTemplate.batchUpdate(
                INSERT_MEZZO_SQL,
                means,
                means.size(),
                (statement, mean) -> {
                    statement.setLong(1, idNeed);
                    statement.setString(2, mean);
                });
    }

    public Optional<NeedPubblicato> findPublishedForClosure(
            final long idNeed,
            final String emailAmministratore) {
        return jdbcTemplate.query(
                        FIND_PUBLISHED_FOR_CLOSURE_SQL,
                        (resultSet, rowNumber) -> new NeedPubblicato(
                                resultSet.getLong("idNeed"),
                                resultSet.getString("nome"),
                                resultSet.getString("nomeEmergenza"),
                                resultSet.getString("indirizzoIntervento"),
                                resultSet.getString("gravita"),
                                resultSet.getInt("numeroVolontariRichiesti"),
                                resultSet.getInt("numeroVolontariAssegnati"),
                                resultSet.getString("stato")),
                        idNeed,
                        emailAmministratore)
                .stream()
                .findFirst();
    }

    public int closeNeed(final long idNeed, final String emailAmministratore) {
        return jdbcTemplate.update(CLOSE_NEED_SQL, idNeed, emailAmministratore);
    }

    public Optional<NeedDaModificare> findNeedForModification(
            final long idNeed,
            final String emailAmministratore) {
        return findNeedForModification(
                FIND_NEED_FOR_MODIFICATION_SQL, idNeed, emailAmministratore);
    }

    public Optional<NeedDaModificare> findNeedForModificationForUpdate(
            final long idNeed,
            final String emailAmministratore) {
        return findNeedForModification(
                FIND_NEED_FOR_MODIFICATION_FOR_UPDATE_SQL, idNeed, emailAmministratore);
    }

    public void updateNeedForAdmin(
            final long idNeed,
            final String emailAmministratore,
            final String nome,
            final String indirizzoIntervento,
            final String cap,
            final String descrizione,
            final String gravita,
            final int numeroVolontariRichiesti,
            final String stato) {
        jdbcTemplate.update(
                UPDATE_NEED_FOR_ADMIN_SQL,
                nome,
                indirizzoIntervento,
                cap,
                descrizione,
                gravita,
                numeroVolontariRichiesti,
                stato,
                idNeed,
                emailAmministratore);
    }

    public void replaceRequiredCompetenciesAndMeans(
            final long idNeed,
            final List<String> competencies,
            final List<String> means) {
        jdbcTemplate.update(DELETE_REQUIRED_COMPETENCIES_SQL, idNeed);
        jdbcTemplate.update(DELETE_REQUIRED_MEANS_SQL, idNeed);
        insertCompetencies(idNeed, competencies);
        insertMeans(idNeed, means);
    }

    public int countNonClosedByEmergencyId(final long idEmergenza) {
        final Integer count = jdbcTemplate.queryForObject(
                COUNT_NON_CLOSED_BY_EMERGENCY_SQL,
                Integer.class,
                idEmergenza);
        return count == null ? 0 : count;
    }

    public List<NeedPubblicato> findPublishedByAdminEmail(final String emailAmministratore) {
        return jdbcTemplate.query(
                FIND_PUBLISHED_BY_ADMIN_EMAIL_SQL,
                (resultSet, rowNumber) -> new NeedPubblicato(
                        resultSet.getLong("idNeed"),
                        resultSet.getString("nome"),
                        resultSet.getString("nomeEmergenza"),
                        resultSet.getString("indirizzoIntervento"),
                        resultSet.getString("gravita"),
                        resultSet.getInt("numeroVolontariRichiesti"),
                        resultSet.getInt("numeroVolontariAssegnati"),
                        resultSet.getString("stato")),
                emailAmministratore);
    }

    public List<NeedConCoordinate> findOpenNeedsWithCoordinates() {
        return jdbcTemplate.query(
                FIND_OPEN_NEEDS_WITH_COORDINATES_SQL,
                (resultSet, rowNumber) -> new NeedConCoordinate(
                        resultSet.getLong("idNeed"),
                        resultSet.getString("nome"),
                        resultSet.getString("categoria"),
                        resultSet.getInt("numeroVolontariAssegnati"),
                        resultSet.getInt("numeroVolontariRichiesti"),
                        new Coordinate(
                                resultSet.getDouble("latitudine"),
                                resultSet.getDouble("longitudine"))));
    }

    public Optional<DettaglioNeed> findDetailsById(final long idNeed) {
        return jdbcTemplate.query(
                        FIND_DETAILS_BY_ID_SQL,
                        (resultSet, rowNumber) -> new DettaglioNeed(
                                resultSet.getLong("idNeed"),
                                resultSet.getString("nome"),
                                resultSet.getString("nomeEmergenza"),
                                resultSet.getString("categoriaEmergenza"),
                                resultSet.getString("indirizzoIntervento"),
                                resultSet.getString("descrizione"),
                                resultSet.getString("gravita"),
                                List.of(),
                                List.of(),
                                resultSet.getInt("numeroVolontariRichiesti"),
                                resultSet.getInt("numeroVolontariAssegnati"),
                                resultSet.getString("stato")),
                        idNeed)
                .stream()
                .findFirst()
                .map(this::includeRequiredResources);
    }

    public Optional<CoperturaNeed> findCoverageByNeedId(final long idNeed) {
        return jdbcTemplate.query(
                        FIND_COVERAGE_BY_NEED_ID_SQL,
                        (resultSet, rowNumber) -> new CoperturaNeed(
                                resultSet.getLong("idNeed"),
                                resultSet.getInt("numeroVolontariAssegnati"),
                                resultSet.getInt("numeroVolontariRichiesti"),
                                resultSet.getString("stato")),
                        idNeed)
                .stream()
                .findFirst();
    }

    public Optional<String> findStateByIdForUpdate(final long idNeed) {
        return jdbcTemplate.query(
                        FIND_STATE_BY_ID_FOR_UPDATE_SQL,
                        (resultSet, rowNumber) -> resultSet.getString("stato"),
                        idNeed)
                .stream()
                .findFirst();
    }

    public List<CoperturaNeed> findCoverageByAdminEmail(final String emailAmministratore) {
        return jdbcTemplate.query(
                FIND_COVERAGE_BY_ADMIN_EMAIL_SQL,
                (resultSet, rowNumber) -> new CoperturaNeed(
                        resultSet.getLong("idNeed"),
                        resultSet.getInt("numeroVolontariAssegnati"),
                        resultSet.getInt("numeroVolontariRichiesti"),
                        resultSet.getString("stato")),
                emailAmministratore);
    }

    public int incrementAssignedVolunteers(final long idNeed) {
        return jdbcTemplate.update(INCREMENT_ASSIGNED_VOLUNTEERS_SQL, idNeed);
    }

    public int decrementAssignedVolunteers(final long idNeed) {
        return jdbcTemplate.update(DECREMENT_ASSIGNED_VOLUNTEERS_SQL, idNeed);
    }

    public List<NeedOpzioneChatbot> findNeedsForChatbot(
            final String emailVolontario) {
        return jdbcTemplate.query(
                FIND_NEEDS_FOR_CHATBOT_SQL,
                (resultSet, rowNumber) -> new NeedOpzioneChatbot(
                        resultSet.getLong("idNeed"),
                        resultSet.getString("nome")),
                emailVolontario);
    }

    public Optional<NeedChatbot> findNeedForChatbot(
            final long idNeed,
            final String emailVolontario) {
        final Optional<NeedChatbot> need = jdbcTemplate.query(
                        FIND_NEED_FOR_CHATBOT_SQL,
                        (resultSet, rowNumber) -> new NeedChatbot(
                                resultSet.getLong("idNeed"),
                                resultSet.getString("nome"),
                                resultSet.getString("descrizione"),
                                resultSet.getString("indirizzoIntervento"),
                                resultSet.getString("cap"),
                                resultSet.getString("gravita"),
                                resultSet.getString("categoria"),
                                List.of(),
                                List.of()),
                        idNeed,
                        emailVolontario)
                .stream()
                .findFirst();
        return need.map(value -> new NeedChatbot(
                value.idNeed(),
                value.nome(),
                value.descrizione(),
                value.indirizzoIntervento(),
                value.cap(),
                value.gravita(),
                value.categoria(),
                findRequiredCompetencies(idNeed),
                findRequiredMeans(idNeed)));
    }

    private DettaglioNeed includeRequiredResources(final DettaglioNeed need) {
        final List<String> competencies = findRequiredCompetencies(need.idNeed());
        final List<String> means = findRequiredMeans(need.idNeed());
        return new DettaglioNeed(
                need.idNeed(),
                need.nome(),
                need.nomeEmergenza(),
                need.categoriaEmergenza(),
                need.indirizzoIntervento(),
                need.descrizione(),
                need.gravita(),
                competencies,
                means,
                need.numeroVolontariRichiesti(),
                need.numeroVolontariAssegnati(),
                need.stato());
    }

    private List<String> findRequiredCompetencies(final long idNeed) {
        return jdbcTemplate.query(
                FIND_REQUIRED_COMPETENCIES_SQL,
                (resultSet, rowNumber) -> resultSet.getString("competenza"),
                idNeed);
    }

    private List<String> findRequiredMeans(final long idNeed) {
        return jdbcTemplate.query(
                FIND_REQUIRED_MEANS_SQL,
                (resultSet, rowNumber) -> resultSet.getString("mezzo"),
                idNeed);
    }

    private Optional<NeedDaModificare> findNeedForModification(
            final String sql,
            final long idNeed,
            final String emailAmministratore) {
        return jdbcTemplate.query(
                        sql,
                        (resultSet, rowNumber) -> new NeedDaModificare(
                                resultSet.getLong("idNeed"),
                                resultSet.getString("nomeEmergenza"),
                                resultSet.getString("nome"),
                                resultSet.getString("indirizzoIntervento"),
                                resultSet.getString("cap"),
                                resultSet.getString("descrizione"),
                                resultSet.getString("gravita"),
                                List.of(),
                                List.of(),
                                resultSet.getInt("numeroVolontariRichiesti"),
                                resultSet.getInt("numeroVolontariAssegnati"),
                                resultSet.getString("stato")),
                        idNeed,
                        emailAmministratore)
                .stream()
                .findFirst()
                .map(this::includeRequiredResourcesForModification);
    }

    private NeedDaModificare includeRequiredResourcesForModification(
            final NeedDaModificare need) {
        return new NeedDaModificare(
                need.idNeed(),
                need.nomeEmergenza(),
                need.nome(),
                need.indirizzoIntervento(),
                need.cap(),
                need.descrizione(),
                need.gravita(),
                findRequiredCompetencies(need.idNeed()),
                findRequiredMeans(need.idNeed()),
                need.numeroVolontariRichiesti(),
                need.numeroVolontariAssegnati(),
                need.stato());
    }
}
