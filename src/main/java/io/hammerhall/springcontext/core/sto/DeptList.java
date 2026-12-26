package io.hammerhall.springcontext.core.sto;

import java.util.Set;

/**
 * Отделы магазина.
 *
 * @param names как они называются: {@code чай}
 */
public record DeptList(Set<String> names) {

    public DeptList {
        names = Set.copyOf(names);
    }
}
