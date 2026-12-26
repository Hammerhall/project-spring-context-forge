package io.hammerhall.springcontext.core.auc;

import java.util.Objects;

/**
 * Типография: печатает каталог для зала и выставляет счёт за каждый заказанный тираж.
 */
public final class PrintHouse {

    private int orders;

    /** Напечатать тираж с этого каталога: новый печатный каталог и ещё один заказ в счёте. */
    public synchronized CatalogPrint print(LotCatalog catalog) {
        Objects.requireNonNull(catalog, "catalog");
        orders++;
        return new CatalogPrint(catalog);
    }

    /** Сколько тиражей заказано. */
    public synchronized int orders() {
        return orders;
    }
}
