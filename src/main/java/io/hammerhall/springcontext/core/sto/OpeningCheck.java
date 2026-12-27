package io.hammerhall.springcontext.core.sto;

import java.util.List;

/** Тот, кому есть что проверить перед открытием филиала. */
public interface OpeningCheck {

    /** Замечания; пусто — всё хорошо. */
    List<Remark> remarks();
}
