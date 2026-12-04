package it.unisa.c16.raduna.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import it.unisa.c16.raduna.model.Coordinate;
import it.unisa.c16.raduna.model.NeedInLista;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class DistanzaServiceTest {

    private final DistanzaService service = new DistanzaService();

    @Test
    @DisplayName("TC_RFGN1_08: distanza simmetrica fra le coordinate")
    void calcolaDistanzaSimmetrica() {
        final Coordinate prima = new Coordinate(40.0, 15.0);
        final Coordinate seconda = new Coordinate(41.0, 15.0);

        assertEquals(111.19, service.calcolaDistanzaKm(prima, seconda), 0.01);
        assertEquals(111.19, service.calcolaDistanzaKm(seconda, prima), 0.01);
    }

    @ParameterizedTest
    @CsvSource({
        "7.4, 7",
        "7.5, 8"
    })
    @DisplayName("TC_RFGN1_08: arrotonda la distanza al chilometro più vicino")
    void arrotondaDistanza(final double distanza, final long arrotondata) {
        final NeedInLista need =
                new NeedInLista(1L, "Need", "Logistica", 2, 15, distanza);

        assertEquals(arrotondata, need.distanzaKmArrotondata());
    }

    @Test
    @DisplayName("TC_RFGN1_08: la distanza nulla resta nulla dopo l'arrotondamento")
    void distanzaNullaRestaNulla() {
        final NeedInLista need =
                new NeedInLista(1L, "Need", "Logistica", 2, 15, null);

        assertNull(need.distanzaKmArrotondata());
    }
}
