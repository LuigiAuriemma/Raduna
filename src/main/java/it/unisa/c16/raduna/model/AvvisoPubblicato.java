package it.unisa.c16.raduna.model;

import java.time.LocalDateTime;

public record AvvisoPubblicato(
        String titolo,
        String testo,
        LocalDateTime dataPubblicazione,
        String nomeEmergenza,
        String nomeCategoria,
        String nomeEnte) {
}
