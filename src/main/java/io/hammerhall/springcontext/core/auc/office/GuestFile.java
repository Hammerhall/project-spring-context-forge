package io.hammerhall.springcontext.core.auc.office;

import io.hammerhall.springcontext.core.auc.hall.Guest;

/**
 * Картотека гостей в конторе.
 */
public final class GuestFile {

    /** Найти карточку гостя. */
    public String card(Guest guest) {
        return "карточка: " + guest.name();
    }
}
