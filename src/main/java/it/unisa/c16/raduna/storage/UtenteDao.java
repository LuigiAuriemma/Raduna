package it.unisa.c16.raduna.storage;

import it.unisa.c16.raduna.domain.CredenzialiUtente;
import java.util.Objects;
import java.util.Optional;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class UtenteDao {

    private static final String FIND_CREDENTIALS_BY_EMAIL_SQL = """
            SELECT email, password, tipoUtente
            FROM utente
            WHERE email = ?
            """;
    private static final String FIND_REFERENCE_POSITION_BY_VOLUNTEER_EMAIL_SQL = """
            SELECT posizioneRiferimento
            FROM utente
            WHERE email = ?
              AND tipoUtente = 'VOLONTARIO'
            """;
    private static final String EXISTS_BY_EMAIL_SQL =
            "SELECT EXISTS (SELECT 1 FROM utente WHERE email = ?)";
    private static final String EXISTS_PUBLIC_ADMIN_BY_EMAIL_SQL = """
            SELECT EXISTS (
                SELECT 1 FROM utente
                WHERE email = ?
                  AND tipoUtente = 'PUBBLICO_AMMINISTRATORE'
            )
            """;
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

    public Optional<CredenzialiUtente> findCredentialsByEmail(String email) {
        return jdbcTemplate.query(
                        FIND_CREDENTIALS_BY_EMAIL_SQL,
                        (resultSet, rowNumber) -> new CredenzialiUtente(
                                resultSet.getString("email"),
                                resultSet.getString("password"),
                                resultSet.getString("tipoUtente")),
                        email)
                .stream()
                .findFirst();
    }

    public Optional<String> findReferencePositionByVolunteerEmail(final String email) {
        return jdbcTemplate.query(
                        FIND_REFERENCE_POSITION_BY_VOLUNTEER_EMAIL_SQL,
                        (resultSet, rowNumber) ->
                                resultSet.getString("posizioneRiferimento"),
                        email)
                .stream()
                .filter(Objects::nonNull)
                .findFirst();
    }

    public boolean existsByEmail(String email) {
        Integer result = jdbcTemplate.queryForObject(
                EXISTS_BY_EMAIL_SQL, Integer.class, email);
        return Integer.valueOf(1).equals(result);
    }

    public boolean existsPublicAdministratorByEmail(String email) {
        Integer result = jdbcTemplate.queryForObject(
                EXISTS_PUBLIC_ADMIN_BY_EMAIL_SQL, Integer.class, email);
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
