package it.unisa.c16.raduna.storage;

import java.util.List;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class CategoriaDao {

    private static final String FIND_ALL_SQL =
            "SELECT nome FROM categoria ORDER BY nome";
    private static final String EXISTS_BY_NAME_SQL =
            "SELECT EXISTS (SELECT 1 FROM categoria WHERE nome = ?)";

    private final JdbcTemplate jdbcTemplate;

    public CategoriaDao(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<String> findAll() {
        return jdbcTemplate.queryForList(FIND_ALL_SQL, String.class);
    }

    public boolean existsByName(String nome) {
        Integer result = jdbcTemplate.queryForObject(
                EXISTS_BY_NAME_SQL, Integer.class, nome);
        return Integer.valueOf(1).equals(result);
    }
}
