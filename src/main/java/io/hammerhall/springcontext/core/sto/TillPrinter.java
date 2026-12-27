package io.hammerhall.springcontext.core.sto;

/** Печатающее устройство кассы: работает, пока в нём лента. */
public interface TillPrinter {

    /** Вставить ленту. */
    void load();

    /** Напечатать строку. */
    void print(String line);

    /** Вынуть ленту. */
    void eject();
}
