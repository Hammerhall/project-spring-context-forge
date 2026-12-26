package io.hammerhall.springcontext.core.sto;

/**
 * Кассовый ряд филиала.
 *
 * @param tills сколько в нём касс; не меньше одной
 */
public record TillRow(int tills) {

    public TillRow {
        if (tills < 1) {
            throw new IllegalArgumentException("В кассовом ряду нужна хотя бы одна касса: " + tills);
        }
    }
}
