package io.hammerhall.springcontext.core.auc;

/** Сделка: от удара молотка до последней подписи. */
public interface Deal extends AutoCloseable {

    /** Номер сделки — из книги, по которой её считают. */
    int number();

    /** Тариф, по которому считают эту сделку. */
    Tariff tariff();

    /** Сколько дом возьмёт с такой цены по этой сделке. */
    Money fee(Money price);

    /** Подписали последнюю бумагу. Второй раз — ничего не меняет. */
    @Override
    void close();
}
