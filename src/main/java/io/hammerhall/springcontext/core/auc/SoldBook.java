package io.hammerhall.springcontext.core.auc;

import java.util.ArrayList;
import java.util.List;

/**
 * Книга продаж: что и за сколько продано.
 */
public final class SoldBook {

    private final List<String> pages = new ArrayList<>();

    /** Вписать проданный лот: {@code L-101 — 18 500 ₽}. */
    public synchronized void enter(String lotNumber, Money price) {
        pages.add(lotNumber + " — " + price);
    }

    /** Все записи по порядку. */
    public synchronized List<String> pages() {
        return List.copyOf(pages);
    }
}
