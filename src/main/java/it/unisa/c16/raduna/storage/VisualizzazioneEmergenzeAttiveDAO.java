package it.unisa.c16.raduna.storage;

import it.unisa.c16.raduna.model.EmergenzaAttivaConNeed;
import it.unisa.c16.raduna.model.NeedAperto;
import java.sql.Date;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.ResultSetExtractor;
import org.springframework.stereotype.Repository;

@Repository
public class VisualizzazioneEmergenzeAttiveDAO {

    private static final String FIND_ACTIVE_EMERGENCIES_WITH_OPEN_NEEDS_SQL = """
            SELECT e.idEmergenza, e.nome AS nomeEmergenza, e.areaGeografica,
                   e.dataInizio, e.nomeCategoria, e.stato AS statoEmergenza,
                   n.idNeed, n.nome AS nomeNeed, n.descrizione, n.indirizzoIntervento,
                   n.cap, z.localita, n.gravita, n.numeroVolontariRichiesti,
                   n.numeroVolontariAssegnati, n.stato AS statoNeed
            FROM emergenza e
            LEFT JOIN need n
                ON n.idEmergenza = e.idEmergenza
                AND LOWER(n.stato) = 'aperto'
            LEFT JOIN zona_cap z ON n.cap = z.cap
            WHERE LOWER(e.stato) = 'attiva'
            ORDER BY e.idEmergenza ASC, n.idNeed ASC
            """;

    private final JdbcTemplate jdbcTemplate;

    public VisualizzazioneEmergenzeAttiveDAO(final JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<EmergenzaAttivaConNeed> findEmergenzeAttiveConNeedAperti() {
        final ResultSetExtractor<List<EmergenzaAttivaConNeed>> resultSetExtractor =
                this::estraiEmergenze;
        return jdbcTemplate.query(
                FIND_ACTIVE_EMERGENCIES_WITH_OPEN_NEEDS_SQL,
                resultSetExtractor);
    }

    private List<EmergenzaAttivaConNeed> estraiEmergenze(final ResultSet resultSet)
            throws SQLException {
        final Map<Long, EmergenzaAccumulator> emergenze = new LinkedHashMap<>();
        while (resultSet.next()) {
            final long idEmergenza = resultSet.getLong("idEmergenza");
            EmergenzaAccumulator emergenza = emergenze.get(idEmergenza);
            if (emergenza == null) {
                final Date dataInizioSql = resultSet.getDate("dataInizio");
                final LocalDate dataInizio =
                        dataInizioSql == null ? null : dataInizioSql.toLocalDate();
                emergenza = new EmergenzaAccumulator(
                        idEmergenza,
                        resultSet.getString("nomeEmergenza"),
                        resultSet.getString("areaGeografica"),
                        dataInizio,
                        resultSet.getString("nomeCategoria"),
                        resultSet.getString("statoEmergenza"));
                emergenze.put(idEmergenza, emergenza);
            }

            final long idNeed = resultSet.getLong("idNeed");
            if (!resultSet.wasNull()) {
                emergenza.aggiungiNeed(new NeedAperto(
                        idNeed,
                        resultSet.getString("nomeNeed"),
                        resultSet.getString("descrizione"),
                        resultSet.getString("indirizzoIntervento"),
                        resultSet.getString("cap"),
                        resultSet.getString("localita"),
                        resultSet.getString("gravita"),
                        resultSet.getInt("numeroVolontariRichiesti"),
                        resultSet.getInt("numeroVolontariAssegnati"),
                        resultSet.getString("statoNeed")));
            }
        }
        return emergenze.values().stream()
                .map(EmergenzaAccumulator::toEmergenzaAttivaConNeed)
                .toList();
    }

    private static final class EmergenzaAccumulator {

        private final long idEmergenza;
        private final String nome;
        private final String areaGeografica;
        private final LocalDate dataInizio;
        private final String nomeCategoria;
        private final String stato;
        private final List<NeedAperto> needAperti = new ArrayList<>();

        private EmergenzaAccumulator(
                final long idEmergenza,
                final String nome,
                final String areaGeografica,
                final LocalDate dataInizio,
                final String nomeCategoria,
                final String stato) {
            this.idEmergenza = idEmergenza;
            this.nome = nome;
            this.areaGeografica = areaGeografica;
            this.dataInizio = dataInizio;
            this.nomeCategoria = nomeCategoria;
            this.stato = stato;
        }

        private void aggiungiNeed(final NeedAperto need) {
            needAperti.add(need);
        }

        private EmergenzaAttivaConNeed toEmergenzaAttivaConNeed() {
            return new EmergenzaAttivaConNeed(
                    idEmergenza,
                    nome,
                    areaGeografica,
                    dataInizio,
                    nomeCategoria,
                    stato,
                    needAperti);
        }
    }
}
