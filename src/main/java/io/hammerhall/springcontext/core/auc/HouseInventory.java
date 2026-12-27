package io.hammerhall.springcontext.core.auc;

import java.util.Set;

/**
 * Опись дома: номера вещей, которые сейчас в доме. Меняется весь день: одни вещи привозят, другие увозят.
 */
public interface HouseInventory {

    /** Есть ли сейчас в доме вещь с таким номером. */
    boolean has(String number);

    /** Все номера, какие есть в эту минуту. */
    Set<String> numbers();
}
