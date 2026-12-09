package it.unisa.c16.raduna.storage;

import it.unisa.c16.raduna.model.Candidatura;
import it.unisa.c16.raduna.model.CandidaturaConPosizione;
import it.unisa.c16.raduna.model.PartecipazioneNeed;
import it.unisa.c16.raduna.model.VoceScoreboard;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class CandidaturaDAO {

    private static final String FIND_IN_VALUTAZIONE_BY_NEED_SQL = """
            SELECT c.idCandidatura, u.nome, u.cognome, u.posizioneRiferimento
            FROM candidatura c
            JOIN utente u
              ON u.email = c.emailVolontario
             AND u.tipoUtente = c.tipoVolontario
            WHERE c.idNeed = ?
              AND c.tipoVolontario = 'VOLONTARIO'
              AND LOWER(c.stato) = 'in attesa di valutazione'
            """;

    private static final String FIND_COMPETENZE_POSSEDUTE_IN_VALUTAZIONE_SQL = """
            SELECT c.idCandidatura, vcp.competenza
            FROM candidatura c
            JOIN volontario_competenza_posseduta vcp
              ON vcp.emailVolontario = c.emailVolontario
             AND vcp.tipoVolontario = c.tipoVolontario
            WHERE c.idNeed = ?
              AND c.tipoVolontario = 'VOLONTARIO'
              AND LOWER(c.stato) = 'in attesa di valutazione'
            ORDER BY c.idCandidatura ASC, vcp.competenza ASC
            """;

    private static final String FIND_MEZZI_POSSEDUTI_IN_VALUTAZIONE_SQL = """
            SELECT c.idCandidatura, vmp.mezzo
            FROM candidatura c
            JOIN volontario_mezzo_posseduto vmp
              ON vmp.emailVolontario = c.emailVolontario
             AND vmp.tipoVolontario = c.tipoVolontario
            WHERE c.idNeed = ?
              AND c.tipoVolontario = 'VOLONTARIO'
              AND LOWER(c.stato) = 'in attesa di valutazione'
            ORDER BY c.idCandidatura ASC, vmp.mezzo ASC
            """;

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

    private static final String FIND_PARTICIPATIONS_BY_VOLUNTEER_SQL = """
            SELECT c.idCandidatura, c.idNeed, n.nome AS nomeNeed,
                   e.nomeCategoria AS categoriaEmergenza, n.gravita AS gravitaNeed,
                   n.indirizzoIntervento, n.stato AS statoNeed,
                   c.stato AS statoPartecipazione, c.dataOraCheckIn,
                   c.dataOraCheckOut, c.puntiOttenuti
            FROM candidatura c
            JOIN need n ON c.idNeed = n.idNeed
            JOIN emergenza e ON n.idEmergenza = e.idEmergenza
            WHERE c.emailVolontario = ?
              AND c.tipoVolontario = 'VOLONTARIO'
            ORDER BY n.nome ASC, c.idCandidatura DESC
            """;

    private static final String FIND_BY_ID_AND_VOLUNTEER_SQL = """
            SELECT idCandidatura, stato, dataOraCheckIn, dataOraCheckOut,
                   puntiOttenuti, emailVolontario, tipoVolontario, idNeed
            FROM candidatura
            WHERE idCandidatura = ?
              AND emailVolontario = ?
              AND tipoVolontario = 'VOLONTARIO'
            """;

    private static final String FIND_BY_ID_AND_VOLUNTEER_FOR_UPDATE_SQL = """
            SELECT idCandidatura, stato, dataOraCheckIn, dataOraCheckOut,
                   puntiOttenuti, emailVolontario, tipoVolontario, idNeed
            FROM candidatura
            WHERE idCandidatura = ?
              AND emailVolontario = ?
              AND tipoVolontario = 'VOLONTARIO'
            FOR UPDATE
            """;

    private static final String UPDATE_STATE_BY_ID_AND_VOLUNTEER_SQL = """
            UPDATE candidatura
            SET stato = 'Annullata'
            WHERE idCandidatura = ?
              AND emailVolontario = ?
              AND tipoVolontario = 'VOLONTARIO'
              AND stato = ?
            """;
    private static final String REGISTER_CHECK_IN_SQL = """
            UPDATE candidatura
            SET stato = 'Presente sul luogo',
                dataOraCheckIn = CURRENT_TIMESTAMP
            WHERE idCandidatura = ?
              AND emailVolontario = ?
              AND tipoVolontario = 'VOLONTARIO'
              AND LOWER(stato) = 'accettata'
              AND dataOraCheckIn IS NULL
              AND dataOraCheckOut IS NULL
            """;
    private static final String REGISTER_CHECK_OUT_SQL = """
            UPDATE candidatura
            SET stato = 'Attività terminata',
                dataOraCheckOut = CURRENT_TIMESTAMP
            WHERE idCandidatura = ?
              AND emailVolontario = ?
              AND tipoVolontario = 'VOLONTARIO'
              AND LOWER(stato) = 'presente sul luogo'
              AND dataOraCheckIn IS NOT NULL
              AND dataOraCheckOut IS NULL
            """;

    private static final String REJECT_PENDING_BY_NEED_SQL = """
            UPDATE candidatura
            SET stato = 'Rifiutata'
            WHERE idNeed = ?
              AND stato = 'In attesa di valutazione'
            """;

    private static final String ACCEPT_PENDING_SELECTED_SQL = """
            UPDATE candidatura
            SET stato = 'Accettata'
            WHERE idCandidatura = ?
              AND idNeed = ?
              AND tipoVolontario = 'VOLONTARIO'
              AND LOWER(stato) = 'in attesa di valutazione'
            """;

    private static final String EXISTS_BY_VOLUNTEER_AND_NEED_SQL = """
            SELECT EXISTS (
                SELECT 1
                FROM candidatura
                WHERE emailVolontario = ?
                  AND idNeed = ?
            )
            """;

    private static final String INSERT_CANDIDATURA_IF_NEED_CANDIDABILE_SQL = """
            INSERT INTO candidatura
                (stato, dataOraCheckIn, dataOraCheckOut, puntiOttenuti,
                 emailVolontario, tipoVolontario, idNeed)
            SELECT 'In attesa di valutazione', NULL, NULL, 0,
                   ?, 'VOLONTARIO', n.idNeed
            FROM need n
            WHERE n.idNeed = ?
              AND LOWER(n.stato) = 'aperto'
              AND n.numeroVolontariAssegnati < n.numeroVolontariRichiesti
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

    public List<PartecipazioneNeed> findPartecipazioniByVolontario(
            final String emailVolontario) {
        return jdbcTemplate.query(
                FIND_PARTICIPATIONS_BY_VOLUNTEER_SQL,
                (resultSet, rowNumber) -> {
                    final Timestamp checkIn = resultSet.getTimestamp("dataOraCheckIn");
                    final Timestamp checkOut = resultSet.getTimestamp("dataOraCheckOut");
                    return new PartecipazioneNeed(
                            resultSet.getLong("idCandidatura"),
                            resultSet.getLong("idNeed"),
                            resultSet.getString("nomeNeed"),
                            resultSet.getString("categoriaEmergenza"),
                            resultSet.getString("gravitaNeed"),
                            resultSet.getString("indirizzoIntervento"),
                            resultSet.getString("statoNeed"),
                            resultSet.getString("statoPartecipazione"),
                            checkIn == null ? null : checkIn.toLocalDateTime(),
                            checkOut == null ? null : checkOut.toLocalDateTime(),
                            resultSet.getInt("puntiOttenuti"));
                },
                emailVolontario);
    }

    public Optional<Candidatura> findByIdAndVolunteerEmail(
            final long idCandidatura,
            final String emailVolontario) {
        return jdbcTemplate.query(
                        FIND_BY_ID_AND_VOLUNTEER_SQL,
                        (resultSet, rowNumber) -> {
                            final Timestamp checkIn =
                                    resultSet.getTimestamp("dataOraCheckIn");
                            final Timestamp checkOut =
                                    resultSet.getTimestamp("dataOraCheckOut");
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
                        idCandidatura,
                        emailVolontario)
                .stream()
                .findFirst();
    }

    public Optional<Candidatura> findByIdAndVolunteerEmailForUpdate(
            final long idCandidatura,
            final String emailVolontario) {
        return jdbcTemplate.query(
                        FIND_BY_ID_AND_VOLUNTEER_FOR_UPDATE_SQL,
                        (resultSet, rowNumber) -> {
                            final Timestamp checkIn =
                                    resultSet.getTimestamp("dataOraCheckIn");
                            final Timestamp checkOut =
                                    resultSet.getTimestamp("dataOraCheckOut");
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
                        idCandidatura,
                        emailVolontario)
                .stream()
                .findFirst();
    }

    public int annullaCandidatura(
            final long idCandidatura,
            final String emailVolontario,
            final String statoAttuale) {
        return jdbcTemplate.update(
                UPDATE_STATE_BY_ID_AND_VOLUNTEER_SQL,
                idCandidatura,
                emailVolontario,
                statoAttuale);
    }

    public int registraCheckIn(
            final long idCandidatura,
            final String emailVolontario) {
        return jdbcTemplate.update(
                REGISTER_CHECK_IN_SQL,
                idCandidatura,
                emailVolontario);
    }

    public boolean esisteCandidaturaPerVolontarioENeed(
            final String emailVolontario,
            final long idNeed) {
        final Integer esistente = jdbcTemplate.queryForObject(
                EXISTS_BY_VOLUNTEER_AND_NEED_SQL,
                Integer.class,
                emailVolontario,
                idNeed);
        return Integer.valueOf(1).equals(esistente);
    }

    public int registraCandidaturaSeNeedCandidabile(
            final String emailVolontario,
            final long idNeed) {
        return jdbcTemplate.update(
                INSERT_CANDIDATURA_IF_NEED_CANDIDABILE_SQL,
                emailVolontario,
                idNeed);
    }

    public int registraCheckOut(
            final long idCandidatura,
            final String emailVolontario) {
        return jdbcTemplate.update(
                REGISTER_CHECK_OUT_SQL,
                idCandidatura,
                emailVolontario);
    }

    public int rejectPendingByNeed(final long idNeed) {
        return jdbcTemplate.update(REJECT_PENDING_BY_NEED_SQL, idNeed);
    }

    public List<Candidatura> findPendingSelectedForUpdate(
            final long idNeed,
            final List<Long> idCandidature) {
        final StringBuilder placeholders = new StringBuilder();
        for (int i = 0; i < idCandidature.size(); i++) {
            if (i > 0) {
                placeholders.append(", ");
            }
            placeholders.append("?");
        }
        final String sql = """
                SELECT idCandidatura, stato, dataOraCheckIn, dataOraCheckOut,
                       puntiOttenuti, emailVolontario, tipoVolontario, idNeed
                FROM candidatura
                WHERE idNeed = ?
                  AND idCandidatura IN ("""
                + placeholders
                + """
                )
                  AND tipoVolontario = 'VOLONTARIO'
                  AND LOWER(stato) = 'in attesa di valutazione'
                FOR UPDATE
                """;
        final Object[] parameters = new Object[idCandidature.size() + 1];
        parameters[0] = idNeed;
        for (int i = 0; i < idCandidature.size(); i++) {
            parameters[i + 1] = idCandidature.get(i);
        }
        return jdbcTemplate.query(
                sql,
                (resultSet, rowNumber) -> {
                    final Timestamp checkIn =
                            resultSet.getTimestamp("dataOraCheckIn");
                    final Timestamp checkOut =
                            resultSet.getTimestamp("dataOraCheckOut");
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
                parameters);
    }

    public int accettaCandidaturaInAttesa(
            final long idCandidatura,
            final long idNeed) {
        return jdbcTemplate.update(
                ACCEPT_PENDING_SELECTED_SQL,
                idCandidatura,
                idNeed);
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

    public List<CandidaturaConPosizione> findCandidatureInValutazione(
            final long idNeed) {
        return jdbcTemplate.query(
                FIND_IN_VALUTAZIONE_BY_NEED_SQL,
                (resultSet, rowNumber) -> new CandidaturaConPosizione(
                        resultSet.getLong("idCandidatura"),
                        resultSet.getString("nome"),
                        resultSet.getString("cognome"),
                        resultSet.getString("posizioneRiferimento")),
                idNeed);
    }

    public Map<Long, List<String>> findCompetenzePosseduteInValutazione(
            final long idNeed) {
        final Map<Long, List<String>> competenze = new LinkedHashMap<>();
        for (RigaRisorsa riga : jdbcTemplate.query(
                FIND_COMPETENZE_POSSEDUTE_IN_VALUTAZIONE_SQL,
                (resultSet, rowNumber) -> new RigaRisorsa(
                        resultSet.getLong("idCandidatura"),
                        resultSet.getString("competenza")),
                idNeed)) {
            competenze.computeIfAbsent(riga.idCandidatura(), key -> new ArrayList<>())
                    .add(riga.nomeRisorsa());
        }
        return competenze;
    }

    public Map<Long, List<String>> findMezziPossedutiInValutazione(
            final long idNeed) {
        final Map<Long, List<String>> mezzi = new LinkedHashMap<>();
        for (RigaRisorsa riga : jdbcTemplate.query(
                FIND_MEZZI_POSSEDUTI_IN_VALUTAZIONE_SQL,
                (resultSet, rowNumber) -> new RigaRisorsa(
                        resultSet.getLong("idCandidatura"),
                        resultSet.getString("mezzo")),
                idNeed)) {
            mezzi.computeIfAbsent(riga.idCandidatura(), key -> new ArrayList<>())
                    .add(riga.nomeRisorsa());
        }
        return mezzi;
    }

    private record RigaRisorsa(long idCandidatura, String nomeRisorsa) {
    }
}
