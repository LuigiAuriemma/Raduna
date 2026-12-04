package it.unisa.c16.raduna.storage;

import it.unisa.c16.raduna.model.Coordinate;
import java.util.Optional;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class ZonaCapDao {

    private static final String EXISTS_BY_CAP_SQL =
            "SELECT EXISTS (SELECT 1 FROM zona_cap WHERE cap = ?)";
    private static final String FIND_COORDINATES_BY_CAP_SQL = """
            SELECT latitudine, longitudine
            FROM zona_cap
            WHERE cap = ?
            """;

    private final JdbcTemplate jdbcTemplate;

    public ZonaCapDao(final JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public boolean existsByCap(final String cap) {
        Integer result = jdbcTemplate.queryForObject(
                EXISTS_BY_CAP_SQL, Integer.class, cap);
        return Integer.valueOf(1).equals(result);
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
}
