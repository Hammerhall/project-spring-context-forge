package io.hammerhall.springcontext.core.auc.counter;

import io.hammerhall.springcontext.core.auc.OffRecord;

/**
 * Карточка владельца: чья вещь и где лежит.
 */
public class OwnerCard {

    /** Записать, чья вещь. */
    public String note(String lot, @OffRecord String owner, int shelf) {
        return lot + " на полке " + shelf;
    }

    /** Где лежит вещь. */
    public String shelf(String lot) {
        return lot + " где-то здесь";
    }
}
