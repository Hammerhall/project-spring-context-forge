package io.hammerhall.springcontext.core.air;

import java.util.List;

/**
 * Чем пользуется табло: какие фразы оно показывает и на каких языках.
 *
 * @param names     имена фраз: {@code boarding}, {@code delay}
 * @param languages языки: {@code ru}, {@code en}
 */
public record BoardPhrases(List<String> names, List<String> languages) {

    public BoardPhrases {
        names = List.copyOf(names);
        languages = List.copyOf(languages);
    }
}
