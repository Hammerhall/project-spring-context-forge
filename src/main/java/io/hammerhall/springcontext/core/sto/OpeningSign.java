package io.hammerhall.springcontext.core.sto;

import java.util.Objects;

/**
 * Вывеска над входом.
 *
 * @param text что на ней написано
 */
public record OpeningSign(String text) {

    public OpeningSign {
        Objects.requireNonNull(text, "text");
    }
}
