package io.hammerhall.springcontext.core.auc;

import java.util.List;

/**
 * Телефонная комната: линии, по которым торгуются те, кто не приехал.
 */
public interface PhoneRoom {

    /** Линии, которые работают сейчас: {@code A}, {@code B}. */
    List<String> lines();
}
