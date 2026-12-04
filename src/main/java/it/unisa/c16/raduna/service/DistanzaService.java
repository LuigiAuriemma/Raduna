package it.unisa.c16.raduna.service;

import it.unisa.c16.raduna.model.Coordinate;
import org.springframework.stereotype.Service;

@Service
public class DistanzaService {

    private static final double RAGGIO_TERRESTRE_MEDIO_KM = 6371.0;

    public double calcolaDistanzaKm(
            final Coordinate origine,
            final Coordinate destinazione) {
        final double latitudineOrigine = Math.toRadians(origine.latitudine());
        final double latitudineDestinazione = Math.toRadians(destinazione.latitudine());
        final double differenzaLatitudine =
                latitudineDestinazione - latitudineOrigine;
        final double differenzaLongitudine = Math.toRadians(
                destinazione.longitudine() - origine.longitudine());
        final double senoLatitudine = Math.sin(differenzaLatitudine / 2.0);
        final double senoLongitudine = Math.sin(differenzaLongitudine / 2.0);
        final double haversine = Math.min(
                1.0,
                Math.max(
                        0.0,
                        senoLatitudine * senoLatitudine
                                + Math.cos(latitudineOrigine)
                                * Math.cos(latitudineDestinazione)
                                * senoLongitudine * senoLongitudine));
        final double angolo = 2.0 * Math.atan2(
                Math.sqrt(haversine),
                Math.sqrt(1.0 - haversine));
        return RAGGIO_TERRESTRE_MEDIO_KM * angolo;
    }
}
