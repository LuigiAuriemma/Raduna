package it.unisa.c16.raduna.storage;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class ZonaCapDao {

    private static final String EXISTS_BY_CAP_SQL =
            "SELECT EXISTS (SELECT 1 FROM zona_cap WHERE cap = ?)";

    private final JdbcTemplate jdbcTemplate;

    public ZonaCapDao(final JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public boolean existsByCap(final String cap) {
        Integer result = jdbcTemplate.queryForObject(
                EXISTS_BY_CAP_SQL, Integer.class, cap);
        return Integer.valueOf(1).equals(result);
    }
}
