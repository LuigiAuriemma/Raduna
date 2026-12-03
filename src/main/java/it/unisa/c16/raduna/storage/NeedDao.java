package it.unisa.c16.raduna.storage;

import it.unisa.c16.raduna.model.NeedPubblicato;
import java.util.List;
import java.util.Optional;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class NeedDao {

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

    private final JdbcTemplate jdbcTemplate;

    public NeedDao(final JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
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
