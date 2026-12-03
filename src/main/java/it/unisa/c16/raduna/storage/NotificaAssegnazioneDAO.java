package it.unisa.c16.raduna.storage;

import it.unisa.c16.raduna.model.EmailAssegnazioneNotice;
import it.unisa.c16.raduna.model.DettaglioIncarico;
import java.util.List;
import java.util.Optional;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class NotificaAssegnazioneDAO {

    private static final String FIND_NOTICE_DATA_SQL = """
            SELECT c.idCandidatura, c.idNeed, u.email AS emailVolontario,
                   u.nome AS nomeVolontario, n.nome AS nomeNeed,
                   n.indirizzoIntervento, n.cap, z.localita
            FROM candidatura c
            JOIN utente u
                ON c.emailVolontario = u.email
                AND c.tipoVolontario = u.tipoUtente
            JOIN need n ON c.idNeed = n.idNeed
            LEFT JOIN zona_cap z ON n.cap = z.cap
            WHERE c.idCandidatura = ?
              AND c.tipoVolontario = 'VOLONTARIO'
              AND LOWER(c.stato) = 'accettata'
            """;

    private static final String FIND_REQUIRED_MEANS_SQL = """
            SELECT mezzo
            FROM need_mezzo_richiesto
            WHERE idNeed = ?
            ORDER BY mezzo ASC
            """;

    private static final String FIND_ASSIGNMENT_DETAILS_SQL = """
            SELECT c.idCandidatura, c.idNeed, n.nome AS nomeNeed,
                   n.descrizione, n.gravita, n.indirizzoIntervento, n.cap, z.localita
            FROM candidatura c
            JOIN need n ON c.idNeed = n.idNeed
            LEFT JOIN zona_cap z ON n.cap = z.cap
            WHERE c.idCandidatura = ?
              AND c.emailVolontario = ?
              AND c.tipoVolontario = 'VOLONTARIO'
              AND LOWER(c.stato) = 'accettata'
            """;

    private final JdbcTemplate jdbcTemplate;

    public NotificaAssegnazioneDAO(final JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public Optional<EmailAssegnazioneNotice> findNoticeDataByCandidaturaId(
            final long idCandidatura) {
        return jdbcTemplate.query(
                        FIND_NOTICE_DATA_SQL,
                        (resultSet, rowNumber) -> new EmailAssegnazioneNotice(
                                resultSet.getLong("idCandidatura"),
                                resultSet.getLong("idNeed"),
                                resultSet.getString("emailVolontario"),
                                resultSet.getString("nomeVolontario"),
                                resultSet.getString("nomeNeed"),
                                resultSet.getString("indirizzoIntervento"),
                                resultSet.getString("cap"),
                                resultSet.getString("localita"),
                                List.of()),
                        idCandidatura)
                .stream()
                .findFirst()
                .map(this::includeRequiredMeans);
    }

    public Optional<DettaglioIncarico> findIncaricoByCandidaturaIdAndVolontario(
            final long idCandidatura,
            final String emailVolontario) {
        return jdbcTemplate.query(
                        FIND_ASSIGNMENT_DETAILS_SQL,
                        (resultSet, rowNumber) -> new DettaglioIncarico(
                                resultSet.getLong("idCandidatura"),
                                resultSet.getLong("idNeed"),
                                resultSet.getString("nomeNeed"),
                                resultSet.getString("descrizione"),
                                resultSet.getString("gravita"),
                                resultSet.getString("indirizzoIntervento"),
                                resultSet.getString("cap"),
                                resultSet.getString("localita"),
                                List.of()),
                        idCandidatura,
                        emailVolontario)
                .stream()
                .findFirst()
                .map(this::includeRequiredMeans);
    }

    private EmailAssegnazioneNotice includeRequiredMeans(
            final EmailAssegnazioneNotice notice) {
        final List<String> means = jdbcTemplate.query(
                FIND_REQUIRED_MEANS_SQL,
                (resultSet, rowNumber) -> resultSet.getString("mezzo"),
                notice.idNeed());
        return new EmailAssegnazioneNotice(
                notice.idCandidatura(),
                notice.idNeed(),
                notice.emailVolontario(),
                notice.nomeVolontario(),
                notice.nomeNeed(),
                notice.indirizzoIntervento(),
                notice.cap(),
                notice.localita(),
                means);
    }

    private DettaglioIncarico includeRequiredMeans(final DettaglioIncarico incarico) {
        final List<String> means = jdbcTemplate.query(
                FIND_REQUIRED_MEANS_SQL,
                (resultSet, rowNumber) -> resultSet.getString("mezzo"),
                incarico.idNeed());
        return new DettaglioIncarico(
                incarico.idCandidatura(),
                incarico.idNeed(),
                incarico.nomeNeed(),
                incarico.descrizione(),
                incarico.gravita(),
                incarico.indirizzoIntervento(),
                incarico.cap(),
                incarico.localita(),
                means);
    }
}
