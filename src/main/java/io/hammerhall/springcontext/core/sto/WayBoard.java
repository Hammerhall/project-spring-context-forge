package io.hammerhall.springcontext.core.sto;

import java.util.List;

/**
 * Способы доставки магазина — в том порядке, в каком их видит покупатель.
 *
 * @param ways способы
 */
public record WayBoard(List<WayToBuyer> ways) {

    public WayBoard {
        ways = List.copyOf(ways);
    }
}
