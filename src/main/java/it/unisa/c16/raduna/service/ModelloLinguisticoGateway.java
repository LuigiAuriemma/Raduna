package it.unisa.c16.raduna.service;

import it.unisa.c16.raduna.model.MessaggioChatbot;
import java.util.List;

public interface ModelloLinguisticoGateway {

    String generaRisposta(String promptSistema, String domanda);

    default String generaRisposta(
            final String promptSistema,
            final List<MessaggioChatbot> cronologia,
            final String domanda) {
        return generaRisposta(promptSistema, domanda);
    }
}
