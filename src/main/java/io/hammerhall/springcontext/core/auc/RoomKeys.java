package io.hammerhall.springcontext.core.auc;

/** Связка ключей от залов. Замок иногда заедает: тогда ключ не поворачивается и метод кончается ошибкой. */
public interface RoomKeys {

    /** Отпереть зал. */
    void unlock(String room);

    /** Запереть зал. */
    void lock(String room);
}
