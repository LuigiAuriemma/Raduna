package it.unisa.c16.raduna.storage;

import it.unisa.c16.raduna.model.Coordinate;
import it.unisa.c16.raduna.model.DatiNeedSollecito;
import it.unisa.c16.raduna.model.VolontarioSollecito;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class SollecitoDAO {

    private static final String FIND_NEED_FOR_SOLLECITO_SQL = """
            SELECT n.idNeed, n.nome, n.indirizzoIntervento, n.cap,
                   n.numeroVolontariRichiesti, n.numeroVolontariAssegnati, n.stato
            FROM need n
            JOIN emergenza e ON e.idEmergenza = n.idEmergenza
            JOIN utente amministratore
              ON amministratore.email = e.emailCreatore
             AND amministratore.tipoUtente = 'PUBBLICO_AMMINISTRATORE'
            WHERE n.idNeed = ?
              AND e.emailCreatore = ?
              AND e.tipoCreatore = 'PUBBLICO_AMMINISTRATORE'
            """;
    private static final String FIND_POTENTIAL_RECIPIENTS_SQL = """
            SELECT u.email, u.posizioneRiferimento, u.raggioDisponibilita
            FROM utente u
            WHERE u.tipoUtente = 'VOLONTARIO'
              AND u.disponibilitaSolleciti = TRUE
              AND NOT EXISTS (
                  SELECT 1
                  FROM candidatura c
                  WHERE c.idNeed = ?
                    AND c.emailVolontario = u.email
                    AND c.tipoVolontario = 'VOLONTARIO'
              )
              AND NOT EXISTS (
                  SELECT 1
                  FROM need_competenza_richiesta ncr
                  WHERE ncr.idNeed = ?
                    AND NOT EXISTS (
                        SELECT 1
                        FROM volontario_competenza_posseduta vcp
                        WHERE vcp.emailVolontario = u.email
                          AND vcp.tipoVolontario = 'VOLONTARIO'
                          AND LOWER(vcp.competenza) = LOWER(ncr.competenza)
                    )
              )
              AND EXISTS (
                  SELECT 1
                  FROM need n
                  JOIN emergenza e ON e.idEmergenza = n.idEmergenza
                  JOIN utente amministratore
                    ON amministratore.email = e.emailCreatore
                   AND amministratore.tipoUtente = 'PUBBLICO_AMMINISTRATORE'
                  WHERE n.idNeed = ?
                    AND e.emailCreatore = ?
                    AND e.tipoCreatore = 'PUBBLICO_AMMINISTRATORE'
                    AND n.stato = 'aperto'
                    AND n.numeroVolontariAssegnati < n.numeroVolontariRichiesti
              )
            ORDER BY u.email ASC
            """;
    private static final String FIND_COORDINATES_BY_CAP_SQL = """
            SELECT latitudine, longitudine
            FROM zona_cap
            WHERE cap = ?
            """;
    private static final String FIND_COORDINATES_BY_CAPS_SQL = """
            SELECT cap, latitudine, longitudine
            FROM zona_cap
            WHERE cap IN (%s)
            """;

    private final JdbcTemplate jdbcTemplate;

    public SollecitoDAO(final JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public Optional<DatiNeedSollecito> findNeedForAdministrator(
            final long idNeed,
            final String emailAmministratore) {
        return jdbcTemplate.query(
                        FIND_NEED_FOR_SOLLECITO_SQL,
                        (resultSet, rowNumber) -> new DatiNeedSollecito(
                                resultSet.getLong("idNeed"),
                                resultSet.getString("nome"),
                                resultSet.getString("indirizzoIntervento"),
                                resultSet.getString("cap"),
                                resultSet.getInt("numeroVolontariRichiesti"),
                                resultSet.getInt("numeroVolontariAssegnati"),
                                resultSet.getString("stato")),
                        idNeed,
                        emailAmministratore)
                .stream()
                .findFirst();
    }

    public List<VolontarioSollecito> findPotentialRecipients(
            final long idNeed,
            final String emailAmministratore) {
        return jdbcTemplate.query(
                FIND_POTENTIAL_RECIPIENTS_SQL,
                (resultSet, rowNumber) -> new VolontarioSollecito(
                        resultSet.getString("email"),
                        resultSet.getString("posizioneRiferimento"),
                        resultSet.getInt("raggioDisponibilita")),
                idNeed,
                idNeed,
                idNeed,
                emailAmministratore);
    }

    public Optional<Coordinate> findCoordinatesByCap(final String cap) {
        return jdbcTemplate.query(
                        FIND_COORDINATES_BY_CAP_SQL,
                        (resultSet, rowNumber) -> new Coordinate(
                                resultSet.getDouble("latitudine"),
                                resultSet.getDouble("longitudine")),
                        cap)
                .stream()
                .findFirst();
    }

    public Map<String, Coordinate> findCoordinatesByCaps(final Set<String> caps) {
        if (caps.isEmpty()) {
            return Map.of();
        }

        final String placeholders = String.join(
                ", ", Collections.nCopies(caps.size(), "?"));
        final Object[] parameters = caps.toArray();
        final String sql = FIND_COORDINATES_BY_CAPS_SQL.formatted(placeholders);
        return jdbcTemplate.query(
                sql,
                resultSet -> {
                    final Map<String, Coordinate> coordinates = new LinkedHashMap<>();
                    while (resultSet.next()) {
                        coordinates.put(
                                resultSet.getString("cap"),
                                new Coordinate(
                                        resultSet.getDouble("latitudine"),
                                        resultSet.getDouble("longitudine")));
                    }
                    return Map.copyOf(coordinates);
                },
                parameters);
    }
}
