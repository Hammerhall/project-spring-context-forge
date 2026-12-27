package io.hammerhall.springcontext.core.auc;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Несгораемый сейф: в нём вещи ждут торгов.
 */
public final class IronSafe {

    private final String maker;
    private final List<String> things = new ArrayList<>();

    /** Сейф, на дверце которого написано, чей он: {@code Сеть домов}. */
    public IronSafe(String maker) {
        this.maker = Objects.requireNonNull(maker, "maker");
    }

    public String maker() {
        return maker;
    }

    /** Положить вещь. */
    public void put(String thing) {
        things.add(thing);
    }

    /** Что внутри — в том порядке, как клали. */
    public List<String> things() {
        return List.copyOf(things);
    }
}
