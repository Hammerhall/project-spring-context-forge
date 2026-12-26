package io.hammerhall.springcontext.core.air;

/**
 * Протокол диспетчерской.
 */
public interface TowerLog {

    /**
     * Записать строку.
     *
     * @param service кто: {@code ApproachDesk}
     * @param words   что сделал: {@code разрешена посадка}
     */
    void write(String service, String words);
}
