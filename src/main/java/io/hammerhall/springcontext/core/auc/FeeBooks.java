package io.hammerhall.springcontext.core.auc;

/** Типография книг: под каждый тариф печатают свою. */
public interface FeeBooks {

    /** Напечатать и открыть книгу. Дело долгое и не всегда удаётся: тогда — ошибка, и книги нет. */
    FeeBook open(Tariff tariff);
}
