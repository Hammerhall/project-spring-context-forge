package io.hammerhall.springcontext.core.sto;

/**
 * Накладная: с ней товар уезжает со склада.
 *
 * @param sender кто и откуда отправил
 */
public record Waybill(String sender) {

    /** Строка на бумаге. */
    public String line() {
        return "Накладная. Отправитель: " + sender;
    }
}
