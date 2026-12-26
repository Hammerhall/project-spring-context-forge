package io.hammerhall.springcontext.core.sto;

/** Загрузка цен: каждая ложится на свой товар. Нет в магазине такого товара — цена пропадает. */
@FunctionalInterface
public interface PriceLoader {

    /**
     * Загрузить цены.
     *
     * @throws RuntimeException если загрузка сорвалась
     */
    void load();
}
