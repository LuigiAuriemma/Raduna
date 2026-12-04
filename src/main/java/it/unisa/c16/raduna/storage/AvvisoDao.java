package it.unisa.c16.raduna.storage;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class AvvisoDao {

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
}
