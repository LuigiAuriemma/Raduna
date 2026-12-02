package it.unisa.c16.raduna.storage;

import it.unisa.c16.raduna.model.VoceScoreboard;
import java.util.List;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class CandidaturaDAO {

    private static final String RECUPERA_CLASSIFICA_SQL = """
            SELECT u.nome, u.cognome,
                   COALESCE(SUM(c.puntiOttenuti), 0) AS puntiTotali
            FROM utente u
            LEFT JOIN candidatura c
                ON c.emailVolontario = u.email
                AND c.tipoVolontario = u.tipoUtente
            WHERE u.tipoUtente = 'VOLONTARIO'
                AND u.visibilitaScoreboard = TRUE
            GROUP BY u.email, u.nome, u.cognome
            ORDER BY puntiTotali DESC, u.cognome ASC, u.nome ASC, u.email ASC
            """;

    private static final String RECUPERA_CLASSIFICA_CATEGORIA_SQL = """
            SELECT u.nome, u.cognome,
                   SUM(c.puntiOttenuti) AS puntiTotali
            FROM utente u
            INNER JOIN candidatura c
                ON c.emailVolontario = u.email
                AND c.tipoVolontario = u.tipoUtente
            INNER JOIN need n
                ON c.idNeed = n.idNeed
            INNER JOIN emergenza e
                ON n.idEmergenza = e.idEmergenza
            WHERE u.tipoUtente = 'VOLONTARIO'
                AND u.visibilitaScoreboard = TRUE
                AND e.nomeCategoria = ?
            GROUP BY u.email, u.nome, u.cognome
            HAVING SUM(c.puntiOttenuti) > 0
            ORDER BY puntiTotali DESC, u.cognome ASC, u.nome ASC, u.email ASC
            """;

    private static final String AGGIORNA_PUNTI_SQL = """
            UPDATE candidatura
            SET puntiOttenuti = ?
            WHERE idCandidatura = ?
            """;

    private final JdbcTemplate jdbcTemplate;

    public CandidaturaDAO(final JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<VoceScoreboard> recuperaClassificaGenerale() {
        return jdbcTemplate.query(
                RECUPERA_CLASSIFICA_SQL,
                (resultSet, rowNum) -> new VoceScoreboard(
                        rowNum + 1,
                        resultSet.getString("nome"),
                        resultSet.getString("cognome"),
                        resultSet.getInt("puntiTotali")));
    }

    public List<VoceScoreboard> recuperaClassificaPerCategoria(
            final String nomeCategoria) {
        return jdbcTemplate.query(
                RECUPERA_CLASSIFICA_CATEGORIA_SQL,
                (resultSet, rowNum) -> new VoceScoreboard(
                        rowNum + 1,
                        resultSet.getString("nome"),
                        resultSet.getString("cognome"),
                        resultSet.getInt("puntiTotali")),
                nomeCategoria);
    }

    public int aggiornaPuntiOttenuti(final long idCandidatura, final int punti) {
        return jdbcTemplate.update(AGGIORNA_PUNTI_SQL, punti, idCandidatura);
    }
}
