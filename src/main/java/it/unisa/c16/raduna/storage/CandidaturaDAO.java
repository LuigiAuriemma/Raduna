package it.unisa.c16.raduna.storage;

import it.unisa.c16.raduna.model.Candidatura;
import it.unisa.c16.raduna.model.VoceScoreboard;
import java.sql.Timestamp;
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

    private static final String REGISTRA_CHECKOUT_AMMINISTRATORE_SQL = """
            UPDATE candidatura c
            JOIN need n ON n.idNeed = c.idNeed
            JOIN emergenza e ON e.idEmergenza = n.idEmergenza
            SET c.dataOraCheckOut = CURRENT_TIMESTAMP
            WHERE c.idCandidatura = ?
              AND c.idNeed = ?
              AND c.stato NOT IN (
                  'In attesa di valutazione',
                  'Rifiutata',
                  'Annullata'
              )
              AND c.dataOraCheckIn IS NOT NULL
              AND c.dataOraCheckOut IS NULL
              AND n.stato IN ('aperto', 'coperto')
              AND e.emailCreatore = ?
              AND e.tipoCreatore = 'PUBBLICO_AMMINISTRATORE'
            """;

    private static final String FIND_BY_NEED_FOR_CLOSURE_SQL = """
            SELECT idCandidatura, stato, dataOraCheckIn, dataOraCheckOut,
                   puntiOttenuti, emailVolontario, tipoVolontario, idNeed
            FROM candidatura
            WHERE idNeed = ?
            FOR UPDATE
            """;

    private static final String REJECT_PENDING_BY_NEED_SQL = """
            UPDATE candidatura
            SET stato = 'Rifiutata'
            WHERE idNeed = ?
              AND stato = 'In attesa di valutazione'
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

    public List<Candidatura> findByNeedForClosure(final long idNeed) {
        return jdbcTemplate.query(
                FIND_BY_NEED_FOR_CLOSURE_SQL,
                (resultSet, rowNumber) -> {
                    final Timestamp checkIn = resultSet.getTimestamp("dataOraCheckIn");
                    final Timestamp checkOut = resultSet.getTimestamp("dataOraCheckOut");
                    return new Candidatura(
                            resultSet.getLong("idCandidatura"),
                            resultSet.getString("stato"),
                            checkIn == null ? null : checkIn.toLocalDateTime(),
                            checkOut == null ? null : checkOut.toLocalDateTime(),
                            resultSet.getInt("puntiOttenuti"),
                            resultSet.getString("emailVolontario"),
                            resultSet.getString("tipoVolontario"),
                            resultSet.getLong("idNeed"));
                },
                idNeed);
    }

    public int rejectPendingByNeed(final long idNeed) {
        return jdbcTemplate.update(REJECT_PENDING_BY_NEED_SQL, idNeed);
    }

    public int aggiornaPuntiOttenuti(final long idCandidatura, final int punti) {
        return jdbcTemplate.update(AGGIORNA_PUNTI_SQL, punti, idCandidatura);
    }

    public int registraCheckOutAmministratore(
            final long idCandidatura,
            final long idNeed,
            final String emailAmministratore) {
        return jdbcTemplate.update(
                REGISTRA_CHECKOUT_AMMINISTRATORE_SQL,
                idCandidatura,
                idNeed,
                emailAmministratore);
    }
}
