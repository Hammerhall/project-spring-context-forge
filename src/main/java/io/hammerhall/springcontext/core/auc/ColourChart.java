package io.hammerhall.springcontext.core.auc;

/**
 * Кому в доме какой цвет: по нему видно, чья пометка.
 */
public interface ColourChart {

    /** Цвет службы; служба — простым именем класса: {@code Cashier}. */
    String colourOf(String service);
}
