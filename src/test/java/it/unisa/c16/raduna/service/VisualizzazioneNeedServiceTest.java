package it.unisa.c16.raduna.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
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
class VisualizzazioneNeedServiceTest {

    private static final String EMAIL_VOLONTARIO = "volontario@example.invalid";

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

    @ParameterizedTest
    @MethodSource("posizioniSenzaCap")
    @DisplayName("TC_RFGN1_10: senza CAP mantiene tutti i Need senza distanza")
    void posizioneSenzaCapMantieneNeedSenzaDistanza(
            final Optional<String> posizione) {
        final List<NeedConCoordinate> needs = List.of(
                need(2L, "Need B", "Logistica", new Coordinate(41.0, 15.0)),
                need(1L, "Need A", "Assistenza", new Coordinate(40.0, 15.0)));
        when(utenteDao.findReferencePositionByVolunteerEmail(EMAIL_VOLONTARIO))
                .thenReturn(posizione);
        when(needDao.findOpenNeedsWithCoordinates()).thenReturn(needs);

        final List<NeedInLista> risultato =
                service.visualizzaNeedAperti(EMAIL_VOLONTARIO);

        assertEquals(2, risultato.size());
        assertEquals(Set.of(1L, 2L), Set.of(
                risultato.get(0).idNeed(),
                risultato.get(1).idNeed()));
        assertNull(risultato.get(0).distanzaKm());
        assertNull(risultato.get(1).distanzaKm());
        verifyNoInteractions(zonaCapDao, distanzaService);
    }

    @Test
    @DisplayName("TC_RFGN1_11: CAP non presente in zona_cap lascia distanza nulla")
    void capNonTrovatoMantieneNeedSenzaDistanza() {
        final List<NeedConCoordinate> needs = List.of(
                need(1L, "Need A", "Assistenza", new Coordinate(40.0, 15.0)));
        when(utenteDao.findReferencePositionByVolunteerEmail(EMAIL_VOLONTARIO))
                .thenReturn(Optional.of("Via Roma 10, 84091 Battipaglia"));
        when(zonaCapDao.findCoordinatesByCap("84091")).thenReturn(Optional.empty());
        when(needDao.findOpenNeedsWithCoordinates()).thenReturn(needs);

        final List<NeedInLista> risultato =
                service.visualizzaNeedAperti(EMAIL_VOLONTARIO);

        assertEquals(1, risultato.size());
        assertNull(risultato.get(0).distanzaKm());
        verify(zonaCapDao).findCoordinatesByCap("84091");
        verifyNoInteractions(distanzaService);
    }

    @ParameterizedTest
    @MethodSource("indirizziConCap")
    @DisplayName("TC_RFGN1_12: estrae il CAP anche con cifre nell'indirizzo")
    void estraeCapDaPosizione(
            final String posizione) {
        when(utenteDao.findReferencePositionByVolunteerEmail(EMAIL_VOLONTARIO))
                .thenReturn(Optional.of(posizione));
        when(zonaCapDao.findCoordinatesByCap("84091"))
                .thenReturn(Optional.of(new Coordinate(40.0, 15.0)));
        when(needDao.findOpenNeedsWithCoordinates()).thenReturn(List.of());

        service.visualizzaNeedAperti(EMAIL_VOLONTARIO);

        verify(zonaCapDao).findCoordinatesByCap("84091");
    }

    @Test
    @DisplayName("TC_RFGN1_08: mantiene la distanza non arrotondata")
    void conservaDistanzaNonArrotondata() {
        final Coordinate coordinateNeed = new Coordinate(41.0, 15.0);
        when(utenteDao.findReferencePositionByVolunteerEmail(EMAIL_VOLONTARIO))
                .thenReturn(Optional.of("Via Roma 10, 84091 Battipaglia"));
        when(zonaCapDao.findCoordinatesByCap("84091"))
                .thenReturn(Optional.of(new Coordinate(40.0, 15.0)));
        when(needDao.findOpenNeedsWithCoordinates())
                .thenReturn(List.of(need(1L, "Need A", "Assistenza", coordinateNeed)));
        when(distanzaService.calcolaDistanzaKm(any(Coordinate.class), any(Coordinate.class)))
                .thenReturn(7.4);

        final List<NeedInLista> risultato =
                service.visualizzaNeedAperti(EMAIL_VOLONTARIO);

        assertEquals(7.4, risultato.get(0).distanzaKm(), 0.0);
    }

    @Test
    @DisplayName("TC_RFGN1_13: ordina per distanza reale e poi per nome e id")
    void ordinaPerDistanzaRealeNomeEId() {
        final List<NeedConCoordinate> needs = List.of(
                need(11L, "Zeta", "Logistica", new Coordinate(1.0, 1.0)),
                need(12L, "Beta", "Logistica", new Coordinate(2.0, 2.0)),
                need(14L, "ALFA", "Logistica", new Coordinate(3.0, 3.0)),
                need(13L, "alfa", "Logistica", new Coordinate(4.0, 4.0)),
                need(10L, "Beta", "Logistica", new Coordinate(5.0, 5.0)));
        configuraPosizioneELista(needs);
        when(distanzaService.calcolaDistanzaKm(any(Coordinate.class), any(Coordinate.class)))
                .thenReturn(7.95, 8.006, 5.0, 5.0, 5.0);

        final List<NeedInLista> risultato =
                service.visualizzaNeedAperti(EMAIL_VOLONTARIO);

        assertEquals(List.of(13L, 14L, 10L, 11L, 12L),
                risultato.stream().map(NeedInLista::idNeed).toList());
    }

    @Test
    @DisplayName("TC_RFGN1_13: senza distanza ordina per nome senza distinzione di caso e id")
    void ordinaSenzaDistanzaPerNomeEId() {
        final List<NeedConCoordinate> needs = List.of(
                need(7L, "Beta", "Logistica", new Coordinate(7.0, 7.0)),
                need(3L, "alfa", "Logistica", new Coordinate(3.0, 3.0)),
                need(2L, "ALFA", "Logistica", new Coordinate(2.0, 2.0)),
                need(1L, "Zeta", "Logistica", new Coordinate(1.0, 1.0)));
        when(utenteDao.findReferencePositionByVolunteerEmail(EMAIL_VOLONTARIO))
                .thenReturn(Optional.empty());
        when(needDao.findOpenNeedsWithCoordinates()).thenReturn(needs);

        final List<NeedInLista> risultato =
                service.visualizzaNeedAperti(EMAIL_VOLONTARIO);

        assertEquals(List.of(2L, 3L, 7L, 1L),
                risultato.stream().map(NeedInLista::idNeed).toList());
    }

    @Test
    @DisplayName("Legge una sola volta le coordinate volontario per più Need")
    void leggeCoordinateVolontarioUnaSolaVolta() {
        final List<NeedConCoordinate> needs = List.of(
                need(1L, "Need A", "Assistenza", new Coordinate(40.0, 15.0)),
                need(2L, "Need B", "Logistica", new Coordinate(41.0, 15.0)));
        configuraPosizioneELista(needs);
        when(distanzaService.calcolaDistanzaKm(any(Coordinate.class), any(Coordinate.class)))
                .thenReturn(1.0, 2.0);

        service.visualizzaNeedAperti(EMAIL_VOLONTARIO);

        verify(utenteDao, times(1))
                .findReferencePositionByVolunteerEmail(EMAIL_VOLONTARIO);
        verify(zonaCapDao, times(1)).findCoordinatesByCap("84091");
    }

    private static Stream<Arguments> posizioniSenzaCap() {
        return Stream.of(
                Arguments.of(Optional.empty()),
                Arguments.of(Optional.of("")),
                Arguments.of(Optional.of("Battipaglia")),
                Arguments.of(Optional.of("Via Roma 12345")));
    }

    private static Stream<Arguments> indirizziConCap() {
        return Stream.of(
                Arguments.of("Via Roma 10, 84091 Battipaglia"),
                Arguments.of("Via Roma 12345, 84091 Battipaglia"));
    }

    private void configuraPosizioneELista(final List<NeedConCoordinate> needs) {
        when(utenteDao.findReferencePositionByVolunteerEmail(EMAIL_VOLONTARIO))
                .thenReturn(Optional.of("Via Roma 10, 84091 Battipaglia"));
        when(zonaCapDao.findCoordinatesByCap("84091"))
                .thenReturn(Optional.of(new Coordinate(40.0, 15.0)));
        when(needDao.findOpenNeedsWithCoordinates()).thenReturn(needs);
    }

    private NeedConCoordinate need(
            final long id,
            final String nome,
            final String categoria,
            final Coordinate coordinate) {
        return new NeedConCoordinate(id, nome, categoria, 2, 15, coordinate);
    }
}
