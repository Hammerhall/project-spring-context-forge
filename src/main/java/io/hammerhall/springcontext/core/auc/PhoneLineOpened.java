package io.hammerhall.springcontext.core.auc;

import java.util.Objects;

/**
 * В телефонной комнате включили ещё одну линию.
 *
 * @param line какую
 */
public record PhoneLineOpened(String line) {

    public PhoneLineOpened {
        Objects.requireNonNull(line, "line");
    }
}
