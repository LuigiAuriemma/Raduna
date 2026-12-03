package it.unisa.c16.raduna.storage;

import it.unisa.c16.raduna.model.Volontario;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class VolontarioDao {

    private static final String INSERT_VOLUNTEER_SQL = """
            INSERT INTO utente (
                email, nome, cognome, password, tipoUtente,
                contattoEmergenza, recapitoTelefonico, raggioDisponibilita,
                posizioneRiferimento, disponibilitaSolleciti,
                visibilitaScoreboard, nomeEnteSottoscrittore
            )
            VALUES (?, ?, ?, ?, 'VOLONTARIO', ?, ?, ?, ?, ?, ?, NULL)
            """;
    private static final String INSERT_COMPETENCE_SQL = """
            INSERT INTO volontario_competenza_posseduta (emailVolontario, competenza)
            VALUES (?, ?)
            """;
    private static final String INSERT_VEHICLE_SQL = """
            INSERT INTO volontario_mezzo_posseduto (emailVolontario, mezzo)
            VALUES (?, ?)
            """;

    private final JdbcTemplate jdbcTemplate;

    public VolontarioDao(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public void insert(Volontario volontario) {
        jdbcTemplate.update(
                INSERT_VOLUNTEER_SQL,
                volontario.email(),
                volontario.nome(),
                volontario.cognome(),
                volontario.passwordHash(),
                volontario.contattoEmergenza(),
                volontario.recapitoTelefonico(),
                volontario.raggioDisponibilita(),
                volontario.posizioneRiferimento(),
                volontario.disponibilitaSolleciti(),
                volontario.visibilitaScoreboard());

        for (String competenza : volontario.competenze()) {
            jdbcTemplate.update(INSERT_COMPETENCE_SQL, volontario.email(), competenza);
        }
        for (String mezzo : volontario.mezziPosseduti()) {
            jdbcTemplate.update(INSERT_VEHICLE_SQL, volontario.email(), mezzo);
        }
    }
}
