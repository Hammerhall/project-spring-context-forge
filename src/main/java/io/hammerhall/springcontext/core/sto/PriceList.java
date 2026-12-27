package io.hammerhall.springcontext.core.sto;

/**
 * Прейскурант магазина: сколько стоит товар без скидки.
 */
@FunctionalInterface
public interface PriceList {

    /** Цена товара в рублях; копеек в ней нет, и кончается она на два нуля. */
    int price(String item);
}
