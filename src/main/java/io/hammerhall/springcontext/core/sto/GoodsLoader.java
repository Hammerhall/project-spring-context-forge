package io.hammerhall.springcontext.core.sto;

/** Загрузка товаров: со склада — в магазин. */
@FunctionalInterface
public interface GoodsLoader {

    /**
     * Загрузить товары.
     *
     * @return сколько товаров загружено
     * @throws RuntimeException если загрузка сорвалась
     */
    int load();
}
