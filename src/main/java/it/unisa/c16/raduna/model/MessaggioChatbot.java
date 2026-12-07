package it.unisa.c16.raduna.model;

import java.io.Serializable;

public record MessaggioChatbot(
        String ruolo,
        String testo,
        String nomeNeed,
        boolean diRiserva) implements Serializable {
}
