package io.hammerhall.springcontext.core.sto;

/** Провод к весам на прилавке. */
public interface ScalesPort {

    /** Поверить весы гирей: дело долгое. */
    void verify();

    /** Подключить. */
    void connect();

    /** Что на весах, в граммах. */
    int grams();

    /** Отключить. */
    void disconnect();
}
