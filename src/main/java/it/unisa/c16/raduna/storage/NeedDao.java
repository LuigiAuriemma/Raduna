package it.unisa.c16.raduna.storage;

import it.unisa.c16.raduna.model.NeedDaPubblicare;
import it.unisa.c16.raduna.model.NeedPubblicato;
import java.sql.Statement;
import java.util.List;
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
}
