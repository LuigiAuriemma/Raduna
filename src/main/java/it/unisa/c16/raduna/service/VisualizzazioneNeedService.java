package it.unisa.c16.raduna.service;

import it.unisa.c16.raduna.model.Coordinate;
import it.unisa.c16.raduna.model.NeedConCoordinate;
import it.unisa.c16.raduna.model.NeedInLista;
import it.unisa.c16.raduna.storage.NeedDao;
import it.unisa.c16.raduna.storage.UtenteDao;
import it.unisa.c16.raduna.storage.ZonaCapDao;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class VisualizzazioneNeedService {

    private static final Pattern CAP_PATTERN =
            Pattern.compile(",\\s*([0-9]{5})\\s+\\p{L}");
    private static final Comparator<NeedInLista> NEED_ORDER =
            Comparator.comparing(
                            NeedInLista::distanzaKm,
                            Comparator.nullsLast(Comparator.naturalOrder()))
                    .thenComparing(NeedInLista::nome, String.CASE_INSENSITIVE_ORDER)
                    .thenComparingLong(NeedInLista::idNeed);

    private final NeedDao needDao;
    private final UtenteDao utenteDao;
    private final ZonaCapDao zonaCapDao;
    private final DistanzaService distanzaService;

    public VisualizzazioneNeedService(
            final NeedDao needDao,
            final UtenteDao utenteDao,
            final ZonaCapDao zonaCapDao,
            final DistanzaService distanzaService) {
        this.needDao = needDao;
        this.utenteDao = utenteDao;
        this.zonaCapDao = zonaCapDao;
        this.distanzaService = distanzaService;
    }

    @Transactional(readOnly = true)
    public List<NeedInLista> visualizzaNeedAperti(final String emailVolontario) {
        final Optional<Coordinate> coordinateVolontario =
                utenteDao.findReferencePositionByVolunteerEmail(emailVolontario)
                        .flatMap(VisualizzazioneNeedService::estraiCap)
                        .flatMap(zonaCapDao::findCoordinatesByCap);
        final List<NeedConCoordinate> needAperti =
                needDao.findOpenNeedsWithCoordinates();

        return needAperti.stream()
                .map(need -> creaNeedInLista(need, coordinateVolontario))
                .sorted(NEED_ORDER)
                .toList();
    }

    private NeedInLista creaNeedInLista(
            final NeedConCoordinate need,
            final Optional<Coordinate> coordinateVolontario) {
        final Double distanzaKm = coordinateVolontario
                .map(coordinate -> distanzaService.calcolaDistanzaKm(
                        coordinate, need.coordinate()))
                .orElse(null);
        return new NeedInLista(
                need.idNeed(),
                need.nome(),
                need.categoria(),
                need.numeroVolontariAssegnati(),
                need.numeroVolontariRichiesti(),
                distanzaKm);
    }

    private static Optional<String> estraiCap(final String posizioneRiferimento) {
        if (posizioneRiferimento == null || posizioneRiferimento.isBlank()) {
            return Optional.empty();
        }
        final Matcher matcher = CAP_PATTERN.matcher(posizioneRiferimento);
        return matcher.find()
                ? Optional.of(matcher.group(1))
                : Optional.empty();
    }
}
