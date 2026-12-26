package io.hammerhall.springcontext.core.sto;

/**
 * Справка о товаре. Каждый ответ ищут на складе, поэтому ждать его долго.
 */
public interface StockFacts {

    /**
     * Сколько штук осталось.
     *
     * @param item что ищут
     * @param city в каком городе; {@code null} — во всех сразу
     */
    int left(String item, String city);

    /** То же, по штрихкоду. */
    int left(long barcode, String city);

    /** На какой полке стоит; {@code null} — в зале товара нет. */
    String shelf(String item);
}
