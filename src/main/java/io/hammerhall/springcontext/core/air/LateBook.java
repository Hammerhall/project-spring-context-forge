package io.hammerhall.springcontext.core.air;

import java.time.Duration;

/**
 * Тетрадь опозданий: кто не уложился в срок.
 */
public interface LateBook {

    /**
     * Записать опоздание.
     *
     * @param service служба: простое имя её класса
     * @param work    имя метода
     * @param took    сколько длилось
     * @param allowed сколько было можно
     */
    void late(String service, String work, Duration took, Duration allowed);
}
