package it.unisa.c16.raduna.storage;

import it.unisa.c16.raduna.model.EmergenzaAttiva;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class EmergenzaDao {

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
