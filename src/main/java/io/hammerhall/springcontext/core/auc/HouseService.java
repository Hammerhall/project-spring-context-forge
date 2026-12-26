package io.hammerhall.springcontext.core.auc;

import java.util.Objects;
import java.util.Set;

/**
 * Служба дома, которую утром поднимают, а вечером укладывают.
 *
 * @param name  имя, у каждой своё
 * @param order место среди тех, кто встаёт или ложится вместе с ней: меньше — раньше
 * @param needs имена служб, без которых она не работает
 */
public record HouseService(String name, int order, Set<String> needs) {

    public HouseService {
        Objects.requireNonNull(name, "name");
        needs = Set.copyOf(needs);
    }
}
