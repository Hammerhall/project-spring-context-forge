package io.hammerhall.springcontext.core.sto;

import java.util.Map;

/**
 * Картотека покупателей. Листать её долго: карт в ней сотни тысяч.
 */
@FunctionalInterface
public interface CardFile {

    /** Прочесть всю картотеку: номер карты — сколько раз покупатель приходил. */
    Map<String, Integer> read();
}
