package io.hammerhall.springcontext.core.air;

import java.util.Map;

/**
 * Весы у стойки: знают нормы багажа и решают, взять ли сумку без доплаты.
 */
public final class BagScale {

    private final int adult;
    private final int child;
    private final Map<String, Integer> routes;

    /**
     * @param adult  норма для взрослого, килограммы
     * @param child  норма для ребёнка, килограммы
     * @param routes направления со своей нормой для взрослого: {@code tokyo → 32}; пусто — таких нет
     */
    public BagScale(int adult, int child, Map<String, Integer> routes) {
        this.adult = adult;
        this.child = child;
        this.routes = Map.copyOf(routes);
    }

    /** Норма взрослого на этом направлении. */
    public int adult(String route) {
        return routes.getOrDefault(route, adult);
    }

    /** Норма ребёнка — одна на всех направлениях. */
    public int child() {
        return child;
    }
}
