package io.hammerhall.springcontext.core.sto;

import java.util.Objects;

/**
 * Витрина: какой её оформили, такой прохожий её и видит.
 */
public final class ShopWindow {

    private final Decor decor;

    public ShopWindow(Decor decor) {
        this.decor = Objects.requireNonNull(decor, "decor");
    }

    /** Что видит прохожий: {@code свет тёплый, манекенов 3, афиша «Скоро праздник»}. */
    public String look() {
        return "свет " + decor.light() + ", манекенов " + decor.mannequins() + ", афиша «" + decor.poster() + "»";
    }
}
