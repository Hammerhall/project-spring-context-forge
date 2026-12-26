package io.hammerhall.springcontext.core.sto;

/** Лента, на которой касса печатает чеки. Строки разных чеков на ней могут идти вперемешку. */
@FunctionalInterface
public interface ReceiptTape {

    /**
     * Напечатать строку.
     *
     * @param receipt номер чека
     * @param line    что печатать
     * @throws RuntimeException строка не напечатана: лента уже закрыта или кончилась бумага
     */
    void print(int receipt, String line);
}
