package io.hammerhall.springcontext.core.auc;

import java.util.List;
import java.util.Objects;

/**
 * Буклет для гостей в зале: весь набор, строка за строкой.
 */
public final class HallBooklet {

    private final TypeSet set;

    public HallBooklet(TypeSet set) {
        this.set = Objects.requireNonNull(set, "set");
    }

    /** Новый оттиск: все строки набора, какие в нём стоят сейчас. */
    public List<String> print() {
        return set.lines();
    }
}
