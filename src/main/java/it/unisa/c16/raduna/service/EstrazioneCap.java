package it.unisa.c16.raduna.service;

import java.util.Optional;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

final class EstrazioneCap {

    private static final Pattern CAP_PATTERN =
            Pattern.compile(",\\s*([0-9]{5})\\s+\\p{L}");

    private EstrazioneCap() {
    }

    static Optional<String> estrai(final String posizioneRiferimento) {
        if (posizioneRiferimento == null || posizioneRiferimento.isBlank()) {
            return Optional.empty();
        }
        final Matcher matcher = CAP_PATTERN.matcher(posizioneRiferimento);
        return matcher.find()
                ? Optional.of(matcher.group(1))
                : Optional.empty();
    }
}
