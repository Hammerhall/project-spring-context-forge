package io.hammerhall.springcontext.core.air;

import java.util.Objects;

/**
 * Обычная резиновая лента.
 *
 * @param <T> что на ней едет
 */
public class RubberBelt<T> implements Belt<T> {

    private final String place;

    /** Лента в этом месте. */
    public RubberBelt(String place) {
        this.place = Objects.requireNonNull(place, "place");
    }

    @Override
    public String place() {
        return place;
    }
}
