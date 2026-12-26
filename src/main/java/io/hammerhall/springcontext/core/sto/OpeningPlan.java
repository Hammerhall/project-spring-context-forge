package io.hammerhall.springcontext.core.sto;

import java.util.Set;

/**
 * План открытия.
 *
 * @param tills имена всех касс магазина
 */
public record OpeningPlan(Set<String> tills) {

    public OpeningPlan {
        tills = Set.copyOf(tills);
    }
}
