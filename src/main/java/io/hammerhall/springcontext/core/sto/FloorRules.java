package io.hammerhall.springcontext.core.sto;

import java.util.Map;
import java.util.Set;

/**
 * Уговор между этажами.
 *
 * @param silent кому к кому нельзя: этаж, а за ним — этажи, которых он не зовёт
 */
public record FloorRules(Map<String, Set<String>> silent) {

    public FloorRules {
        silent = Map.copyOf(silent);
    }
}
