package io.hammerhall.springcontext.core.sto;

import java.util.Objects;

/**
 * Игрушка.
 *
 * @param name что это: «юла»
 */
public record Toy(String name) {

    public Toy {
        Objects.requireNonNull(name, "name");
    }
}
