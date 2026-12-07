package it.unisa.c16.raduna.storage;

import it.unisa.c16.raduna.model.AvvisoPubblicato;
import java.util.List;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class AvvisoDao {

    private static final String FIND_BY_ACTIVE_EMERGENCIES_SQL = """
            SELECT a.titolo, a.testo, a.dataPubblicazione,
                   e.nome AS nomeEmergenza, e.nomeCategoria,
                   creatore.nomeEnteSottoscrittore AS nomeEnte
            FROM avviso a
            JOIN emergenza e
                ON e.idEmergenza = a.idEmergenza
            LEFT JOIN utente creatore
                ON creatore.email = e.emailCreatore
                AND creatore.tipoUtente = e.tipoCreatore
            WHERE LOWER(e.stato) = 'attiva'
            ORDER BY a.dataPubblicazione DESC, a.idAvviso DESC
            """;

    private static final String INSERT_SQL = """
            INSERT INTO avviso (titolo, testo, dataPubblicazione, idEmergenza)
            VALUES (?, ?, CURRENT_TIMESTAMP, ?)
            """;

    private final JdbcTemplate jdbcTemplate;

    public AvvisoDao(final JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public int insert(final String titolo, final String testo, final long idEmergenza) {
        return jdbcTemplate.update(INSERT_SQL, titolo, testo, idEmergenza);
    }

    public List<AvvisoPubblicato> findByEmergenzeAttive() {
        return jdbcTemplate.query(
                FIND_BY_ACTIVE_EMERGENCIES_SQL,
                (resultSet, rowNumber) -> new AvvisoPubblicato(
                        resultSet.getString("titolo"),
                        resultSet.getString("testo"),
                        resultSet.getTimestamp("dataPubblicazione").toLocalDateTime(),
                        resultSet.getString("nomeEmergenza"),
                        resultSet.getString("nomeCategoria"),
                        resultSet.getString("nomeEnte")));
    }
}
