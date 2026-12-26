package io.hammerhall.springcontext.core.sto;

import java.util.List;
import java.util.Objects;
import java.util.Set;

/**
 * Часть, которую привёз поставщик.
 *
 * @param name   имя: {@code north.scales}
 * @param after  после каких частей её подключают
 * @param before раньше каких
 * @param checks когда её берут; пусто — всегда
 * @param items  что в ней, по порядку
 */
public record SupplyPart(String name, Set<String> after, Set<String> before, List<SupplyCheck> checks, List<SupplyItem> items) {

    public SupplyPart {
        Objects.requireNonNull(name, "name");
        after = Set.copyOf(after);
        before = Set.copyOf(before);
        checks = List.copyOf(checks);
        items = List.copyOf(items);
    }
}
