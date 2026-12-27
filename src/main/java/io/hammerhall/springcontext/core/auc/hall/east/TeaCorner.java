package io.hammerhall.springcontext.core.auc.hall.east;

import io.hammerhall.springcontext.core.auc.hall.Guest;

/**
 * Чайный уголок в восточном крыле.
 */
public class TeaCorner {

    /** Налить гостю чаю. */
    public String pour(Guest guest) {
        return guest.name() + ": чай с лимоном";
    }

    /** Подогреть воду. */
    public String warmUp() {
        return "вода горячая";
    }
}
