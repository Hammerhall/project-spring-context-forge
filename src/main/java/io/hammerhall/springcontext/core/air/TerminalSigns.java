package io.hammerhall.springcontext.core.air;

import java.util.Map;
import java.util.Optional;

/**
 * Надписи одного табло: одно и то же — на разных языках.
 *
 * @param byLanguage код языка — надпись: {@code en} — «Arrivals»
 */
public record TerminalSigns(Map<String, String> byLanguage) {

    public TerminalSigns {
        byLanguage = Map.copyOf(byLanguage);
    }

    /** Надпись на этом языке; пусто — перевода нет. */
    public Optional<String> in(String language) {
        return Optional.ofNullable(byLanguage.get(language));
    }
}
