package it.unisa.c16.raduna.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

import it.unisa.c16.raduna.model.Coordinate;
import it.unisa.c16.raduna.model.NeedConCoordinate;
import it.unisa.c16.raduna.model.NeedInLista;
import it.unisa.c16.raduna.storage.CategoriaDao;
import it.unisa.c16.raduna.storage.NeedDao;
import it.unisa.c16.raduna.storage.UtenteDao;
import it.unisa.c16.raduna.storage.ZonaCapDao;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Stream;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class FiltraggioNeedServiceTest {

    private static final String EMAIL_VOLONTARIO = "volontario@example.invalid";
    private static final String POSIZIONE_VOLONTARIO =
            "Via Roma 10, 47035 Gambettola";
    private static final Coordinate COORDINATE_VOLONTARIO =
            new Coordinate(44.117500, 12.337000);
    private static final List<String> CATEGORIE =
            List.of("Alluvioni", "Incendi", "Terremoti");

    @Mock
    private CategoriaDao categoriaDao;

    @Mock
    private NeedDao needDao;

    @Mock
    private UtenteDao utenteDao;

    @Mock
    private ZonaCapDao zonaCapDao;

    @Mock
    private DistanzaService distanzaService;

    @InjectMocks
    private VisualizzazioneNeedService service;

    @Test
    @DisplayName("TC_RFGN7_10: include il limite ed esclude le distanze maggiori")
    void includeIlLimiteEdEscludeDistanzeMaggiori() {
        configuraPosizione();
        when(needDao.findOpenNeedsWithCoordinates()).thenReturn(List.of(
                creaNeed(1L, "Need al limite", "Alluvioni"),
                creaNeed(2L, "Need oltre il limite", "Alluvioni")));
        when(distanzaService.calcolaDistanzaKm(
                any(Coordinate.class), any(Coordinate.class)))
                .thenReturn(15.0, 15.4);

        final List<NeedInLista> risultato =
                service.filtraNeedAperti(EMAIL_VOLONTARIO, "", "15");

        assertEquals(List.of("Need al limite"),
                risultato.stream().map(NeedInLista::nome).toList());
    }

    @ParameterizedTest
    @MethodSource("formatiDecimaliValidi")
    @DisplayName("TC_RFGN7_11: accetta separatori decimali e spazi esterni")
    void accettaFormatiDecimaliValidi(final String distanza) {
        configuraPosizione();
        when(needDao.findOpenNeedsWithCoordinates()).thenReturn(List.of(
                creaNeed(1L, "Need incluso", "Alluvioni"),
                creaNeed(2L, "Need escluso", "Alluvioni")));
        when(distanzaService.calcolaDistanzaKm(
                any(Coordinate.class), any(Coordinate.class)))
                .thenReturn(7.5, 7.51);

        final List<NeedInLista> risultato =
                service.filtraNeedAperti(EMAIL_VOLONTARIO, "", distanza);

        assertEquals(List.of("Need incluso"),
                risultato.stream().map(NeedInLista::nome).toList());
    }

    @ParameterizedTest
    @MethodSource("formatiDecimaliNonValidi")
    @DisplayName("TC_RFGN7_12: rifiuta i formati non numerici della distanza")
    void rifiutaFormatiNonValidi(final String distanza) {
        final FiltroNeedException eccezione = assertThrows(
                FiltroNeedException.class,
                () -> service.filtraNeedAperti(
                        EMAIL_VOLONTARIO, "", distanza));

        assertEquals(
                "La distanza massima deve essere un numero, ad esempio 15 o 7,5.",
                eccezione.getMessage());
        assertEquals(Set.of("distanzaMassima"), eccezione.campiErrore());
        verifyNoInteractions(needDao);
    }

    @Test
    @DisplayName("TC_RFGN7_13: rifiuta una categoria inesistente")
    void rifiutaCategoriaInesistente() {
        when(categoriaDao.findAll()).thenReturn(CATEGORIE);

        final FiltroNeedException eccezione = assertThrows(
                FiltroNeedException.class,
                () -> service.filtraNeedAperti(
                        EMAIL_VOLONTARIO, "Atlantide", ""));

        assertEquals("Seleziona una categoria valida.", eccezione.getMessage());
        assertEquals(Set.of("categoria"), eccezione.campiErrore());
        verifyNoInteractions(needDao);
    }

    @Test
    @DisplayName("TC_RFGN7_14: segnala categoria e distanza non valide")
    void segnalaCategoriaEDistanzaNonValide() {
        when(categoriaDao.findAll()).thenReturn(CATEGORIE);

        final FiltroNeedException eccezione = assertThrows(
                FiltroNeedException.class,
                () -> service.filtraNeedAperti(
                        EMAIL_VOLONTARIO, "Atlantide", "quindici"));

        assertEquals(
                "Correggi la categoria e la distanza massima: la distanza deve "
                        + "essere un numero maggiore di 0.",
                eccezione.getMessage());
        assertEquals(Set.of("categoria", "distanzaMassima"),
                eccezione.campiErrore());
        verifyNoInteractions(needDao);
    }

    @ParameterizedTest
    @MethodSource("criteriVuoti")
    @DisplayName("TC_RFGN7_15: rifiuta valori nulli o vuoti senza leggere i DAO")
    void rifiutaCriteriVuoti(
            final String categoria,
            final String distanza) {
        final FiltroNeedException eccezione = assertThrows(
                FiltroNeedException.class,
                () -> service.filtraNeedAperti(
                        EMAIL_VOLONTARIO, categoria, distanza));

        assertEquals(
                "Inserisci almeno un criterio: categoria o distanza massima.",
                eccezione.getMessage());
        assertEquals(Set.of("categoria", "distanzaMassima"),
                eccezione.campiErrore());
        verifyNoInteractions(needDao, categoriaDao);
    }

    @Test
    @DisplayName("TC_RFGN7_16: filtra per categoria senza posizione disponibile")
    void filtraPerCategoriaSenzaPosizione() {
        when(categoriaDao.findAll()).thenReturn(CATEGORIE);
        when(utenteDao.findReferencePositionByVolunteerEmail(EMAIL_VOLONTARIO))
                .thenReturn(Optional.empty());
        when(needDao.findOpenNeedsWithCoordinates()).thenReturn(List.of(
                creaNeed(1L, "Need Alluvioni", "Alluvioni"),
                creaNeed(2L, "Need Incendi", "Incendi")));

        final List<NeedInLista> risultato =
                service.filtraNeedAperti(EMAIL_VOLONTARIO, "Alluvioni", "");

        assertEquals(List.of("Need Alluvioni"),
                risultato.stream().map(NeedInLista::nome).toList());
    }

    @Test
    @DisplayName("TC_RFGN7_17: restituisce lista vuota senza errore se non ci sono Need")
    void restituisceListaVuotaSenzaNeedAperti() {
        configuraPosizione();
        when(needDao.findOpenNeedsWithCoordinates()).thenReturn(List.of());

        final List<NeedInLista> risultato =
                service.filtraNeedAperti(EMAIL_VOLONTARIO, "", "15");

        assertEquals(List.of(), risultato);
    }

    @Test
    @DisplayName("TC_RFGN7_18: conserva l'ordine della lista dopo il filtro")
    void conservaOrdineDellaListaDopoIlFiltro() {
        when(categoriaDao.findAll()).thenReturn(CATEGORIE);
        when(utenteDao.findReferencePositionByVolunteerEmail(EMAIL_VOLONTARIO))
                .thenReturn(Optional.empty());
        when(needDao.findOpenNeedsWithCoordinates()).thenReturn(List.of(
                creaNeed(1L, "Need C", "Alluvioni"),
                creaNeed(2L, "Need B", "Incendi"),
                creaNeed(3L, "Need A", "Alluvioni")));

        final List<NeedInLista> risultato =
                service.filtraNeedAperti(EMAIL_VOLONTARIO, "Alluvioni", "");

        assertEquals(List.of(3L, 1L),
                risultato.stream().map(NeedInLista::idNeed).toList());
    }

    private static Stream<Arguments> formatiDecimaliValidi() {
        return Stream.of(
                Arguments.of("7.5"),
                Arguments.of("7,5"),
                Arguments.of(" 7,5 "));
    }

    private static Stream<Arguments> formatiDecimaliNonValidi() {
        return Stream.of(
                Arguments.of("15 km"),
                Arguments.of("1.000,5"),
                Arguments.of("15."),
                Arguments.of(",5"),
                Arguments.of("+5"),
                Arguments.of("1e2"));
    }

    private static Stream<Arguments> criteriVuoti() {
        return Stream.of(
                Arguments.of(null, null),
                Arguments.of("", ""),
                Arguments.of("  ", "   "),
                Arguments.of(null, " "),
                Arguments.of(" ", null));
    }

    private void configuraPosizione() {
        when(utenteDao.findReferencePositionByVolunteerEmail(EMAIL_VOLONTARIO))
                .thenReturn(Optional.of(POSIZIONE_VOLONTARIO));
        when(zonaCapDao.findCoordinatesByCap("47035"))
                .thenReturn(Optional.of(COORDINATE_VOLONTARIO));
    }

    private NeedConCoordinate creaNeed(
            final long id,
            final String nome,
            final String categoria) {
        return new NeedConCoordinate(
                id,
                nome,
                categoria,
                1,
                5,
                new Coordinate(44.1, 12.3));
    }
}
