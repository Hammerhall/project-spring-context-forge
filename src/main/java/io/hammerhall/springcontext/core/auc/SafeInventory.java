package io.hammerhall.springcontext.core.auc;

import java.util.List;

/**
 * Опись сейфа: что в нём лежит, полка за полкой. Составленную опись не правят — составляют новую.
 *
 * @param items вещи по порядку
 */
public record SafeInventory(List<SafeItem> items) {

    private static final List<SafeItem> TODAY = List.of(
            new SafeItem(1, "Жемчужные бусы, 1920-е", Money.rubles(90_000)),
            new SafeItem(2, "Табакерка с эмалью, XVIII век", Money.rubles(240_000)),
            new SafeItem(3, "Перстень с гранатом, 1898", Money.rubles(75_000)));

    public SafeInventory {
        items = List.copyOf(items);
    }

    /** Опись на сегодня. Каждый вызов — <b>новая</b> опись с теми же вещами. */
    public static SafeInventory today() {
        return new SafeInventory(TODAY);
    }
}
