package it.unisa.c16.raduna.service;

import it.unisa.c16.raduna.model.Coordinate;
import it.unisa.c16.raduna.model.DettaglioNeed;
import it.unisa.c16.raduna.model.NeedConCoordinate;
import it.unisa.c16.raduna.model.NeedInLista;
import it.unisa.c16.raduna.storage.CategoriaDao;
import it.unisa.c16.raduna.storage.NeedDao;
import it.unisa.c16.raduna.storage.UtenteDao;
import it.unisa.c16.raduna.storage.ZonaCapDao;
import java.math.BigDecimal;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class VisualizzazioneNeedService {

    private static final Pattern CAP_PATTERN =
            Pattern.compile(",\\s*([0-9]{5})\\s+\\p{L}");
    private static final Pattern DISTANZA_PATTERN =
            Pattern.compile("^-?\\d+([.,]\\d+)?$");
    private static final String ERRORE_NESSUN_CRITERIO =
            "Inserisci almeno un criterio: categoria o distanza massima.";
    private static final String ERRORE_CATEGORIA =
            "Seleziona una categoria valida.";
    private static final String ERRORE_DISTANZA_NON_NUMERICA =
            "La distanza massima deve essere un numero, ad esempio 15 o 7,5.";
    private static final String ERRORE_DISTANZA_NON_POSITIVA =
            "La distanza massima deve essere maggiore di 0.";
    private static final String ERRORE_CATEGORIA_E_DISTANZA =
            "Correggi la categoria e la distanza massima: la distanza deve essere "
                    + "un numero maggiore di 0.";
    private static final String ERRORE_POSIZIONE_NON_DISPONIBILE =
            "La tua posizione di riferimento non è disponibile: non è possibile "
                    + "filtrare per distanza.";
    private static final Comparator<NeedInLista> NEED_ORDER =
            Comparator.comparing(
                            NeedInLista::distanzaKm,
                            Comparator.nullsLast(Comparator.naturalOrder()))
                    .thenComparing(NeedInLista::nome, String.CASE_INSENSITIVE_ORDER)
                    .thenComparingLong(NeedInLista::idNeed);

    private final NeedDao needDao;
    private final CategoriaDao categoriaDao;
    private final UtenteDao utenteDao;
    private final ZonaCapDao zonaCapDao;
    private final DistanzaService distanzaService;

    public VisualizzazioneNeedService(
            final NeedDao needDao,
            final CategoriaDao categoriaDao,
            final UtenteDao utenteDao,
            final ZonaCapDao zonaCapDao,
            final DistanzaService distanzaService) {
        this.needDao = needDao;
        this.categoriaDao = categoriaDao;
        this.utenteDao = utenteDao;
        this.zonaCapDao = zonaCapDao;
        this.distanzaService = distanzaService;
    }

    @Transactional(readOnly = true)
    public List<String> categorieDisponibili() {
        return List.copyOf(categoriaDao.findAll());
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

    @Transactional(readOnly = true)
    public Optional<DettaglioNeed> visualizzaDettagliNeed(final long idNeed) {
        return needDao.findDetailsById(idNeed);
    }

    @Transactional(readOnly = true)
    public List<NeedInLista> filtraNeedAperti(
            final String emailVolontario,
            final String categoria,
            final String distanzaMassima) {
        final String categoriaNormalizzata = normalizza(categoria);
        final String distanzaNormalizzata = normalizza(distanzaMassima);
        if (categoriaNormalizzata.isEmpty() && distanzaNormalizzata.isEmpty()) {
            throw new FiltroNeedException(
                    ERRORE_NESSUN_CRITERIO,
                    Set.of("categoria", "distanzaMassima"));
        }

        final boolean categoriaScelta = !categoriaNormalizzata.isEmpty();
        final boolean distanzaScelta = !distanzaNormalizzata.isEmpty();
        final boolean categoriaNonValida = categoriaScelta
                && !categoriaDao.findAll().contains(categoriaNormalizzata);
        BigDecimal distanzaMassimaNumerica = null;
        String erroreDistanza = null;
        if (distanzaScelta) {
            if (!DISTANZA_PATTERN.matcher(distanzaNormalizzata).matches()) {
                erroreDistanza = ERRORE_DISTANZA_NON_NUMERICA;
            } else {
                distanzaMassimaNumerica = new BigDecimal(
                        distanzaNormalizzata.replace(',', '.'));
                if (distanzaMassimaNumerica.compareTo(BigDecimal.ZERO) <= 0) {
                    erroreDistanza = ERRORE_DISTANZA_NON_POSITIVA;
                }
            }
        }

        if (categoriaNonValida && erroreDistanza != null) {
            throw new FiltroNeedException(
                    ERRORE_CATEGORIA_E_DISTANZA,
                    Set.of("categoria", "distanzaMassima"));
        }
        if (categoriaNonValida) {
            throw new FiltroNeedException(
                    ERRORE_CATEGORIA, Set.of("categoria"));
        }
        if (erroreDistanza != null) {
            throw new FiltroNeedException(
                    erroreDistanza, Set.of("distanzaMassima"));
        }

        final List<NeedInLista> needs = visualizzaNeedAperti(emailVolontario);
        if (distanzaScelta
                && !needs.isEmpty()
                && needs.stream().allMatch(need -> need.distanzaKm() == null)) {
            throw new FiltroNeedException(
                    ERRORE_POSIZIONE_NON_DISPONIBILE,
                    Set.of("distanzaMassima"));
        }

        final BigDecimal distanzaMassimaValidata = distanzaMassimaNumerica;
        return needs.stream()
                .filter(need -> !categoriaScelta
                        || categoriaNormalizzata.equals(need.categoria()))
                .filter(need -> !distanzaScelta
                        || need.distanzaKm() != null
                        && BigDecimal.valueOf(need.distanzaKm())
                                .compareTo(distanzaMassimaValidata) <= 0)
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

    private static String normalizza(final String valore) {
        return valore == null ? "" : valore.trim();
    }
}
