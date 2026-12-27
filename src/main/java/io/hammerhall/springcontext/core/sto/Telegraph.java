package io.hammerhall.springcontext.core.sto;

/** Телеграф: работает, даже когда магазин закрыт. */
@FunctionalInterface
public interface Telegraph {

    /**
     * Отправить телеграмму.
     *
     * @param to   кому: имя управляющего или «контора»
     * @param text что в ней
     */
    void send(String to, String text);
}
