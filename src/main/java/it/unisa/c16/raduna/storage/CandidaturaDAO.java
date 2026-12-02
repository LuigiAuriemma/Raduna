package it.unisa.c16.raduna.storage;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class CandidaturaDAO {

    private static final String AGGIORNA_PUNTI_SQL = """
            UPDATE candidatura
            SET puntiOttenuti = ?
            WHERE idCandidatura = ?
            """;

    private final JdbcTemplate jdbcTemplate;

    public CandidaturaDAO(final JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public int aggiornaPuntiOttenuti(final long idCandidatura, final int punti) {
        return jdbcTemplate.update(AGGIORNA_PUNTI_SQL, punti, idCandidatura);
    }
}
