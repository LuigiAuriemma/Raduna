package it.unisa.c16.raduna.storage;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class UtenteDao {

    private static final String EXISTS_BY_EMAIL_SQL =
            "SELECT EXISTS (SELECT 1 FROM utente WHERE email = ?)";
    private static final String EXISTS_ADMIN_FOR_ENTITY_SQL = """
            SELECT EXISTS (
                SELECT 1 FROM utente
                WHERE nomeEnteSottoscrittore = ?
                  AND tipoUtente = 'PUBBLICO_AMMINISTRATORE'
            )
            """;
    private static final String INSERT_ADMIN_SQL = """
            INSERT INTO utente
                (email, nome, cognome, password, tipoUtente, nomeEnteSottoscrittore)
            VALUES (?, ?, ?, ?, 'PUBBLICO_AMMINISTRATORE', ?)
            """;

    private final JdbcTemplate jdbcTemplate;

    public UtenteDao(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public boolean existsByEmail(String email) {
        Integer result = jdbcTemplate.queryForObject(
                EXISTS_BY_EMAIL_SQL, Integer.class, email);
        return Integer.valueOf(1).equals(result);
    }

    public boolean existsPublicAdministratorForEnte(String nomeEnte) {
        Integer result = jdbcTemplate.queryForObject(
                EXISTS_ADMIN_FOR_ENTITY_SQL, Integer.class, nomeEnte);
        return Integer.valueOf(1).equals(result);
    }

    public void insertPublicAdministrator(
            String email,
            String nome,
            String cognome,
            String passwordHash,
            String nomeEnte) {
        jdbcTemplate.update(
                INSERT_ADMIN_SQL, email, nome, cognome, passwordHash, nomeEnte);
    }
}
