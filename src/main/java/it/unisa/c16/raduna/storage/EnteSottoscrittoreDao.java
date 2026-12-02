package it.unisa.c16.raduna.storage;

import it.unisa.c16.raduna.domain.EnteRegistrabile;
import java.util.List;
import java.util.Optional;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class EnteSottoscrittoreDao {

    private static final String FIND_BY_LICENSE_SQL = """
            SELECT e.nome, (u.email IS NOT NULL) AS amministratoreAssociato
            FROM ente_sottoscrittore e
            LEFT JOIN utente u ON u.nomeEnteSottoscrittore = e.nome
            WHERE e.codiceLicenza = ?
            """;

    private final JdbcTemplate jdbcTemplate;

    public EnteSottoscrittoreDao(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public Optional<EnteRegistrabile> findByCodiceLicenza(String codiceLicenza) {
        List<EnteRegistrabile> enti = jdbcTemplate.query(
                FIND_BY_LICENSE_SQL,
                (resultSet, rowNumber) -> new EnteRegistrabile(
                        resultSet.getString("nome"),
                        resultSet.getBoolean("amministratoreAssociato")),
                codiceLicenza);
        if (enti.isEmpty()) {
            return Optional.empty();
        }
        return Optional.of(enti.get(0));
    }
}
