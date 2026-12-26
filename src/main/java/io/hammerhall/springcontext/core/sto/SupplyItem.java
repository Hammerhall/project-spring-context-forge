package io.hammerhall.springcontext.core.sto;

import java.util.List;
import java.util.Objects;

/**
 * Вещь, которую привезла часть.
 *
 * @param type   что это
 * @param checks когда её берут; пусто — всегда
 */
public record SupplyItem(Class<?> type, List<SupplyCheck> checks) {

    public SupplyItem {
        Objects.requireNonNull(type, "type");
        checks = List.copyOf(checks);
    }
}
