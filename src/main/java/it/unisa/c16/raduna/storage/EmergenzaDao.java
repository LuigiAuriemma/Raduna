package it.unisa.c16.raduna.storage;

import java.time.LocalDate;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class EmergenzaDao {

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
