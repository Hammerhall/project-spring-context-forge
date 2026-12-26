package io.hammerhall.springcontext.core.air;

import java.util.List;

/**
 * Обзвон пассажиров, когда у рейса сменился выход.
 */
public interface GateCalls {

    /**
     * Обзвонить всех: {@code moved(List.of("Орлова", "Гусев"), "14")}. Метод возвращается сразу, звонят потом, в фоне.
     */
    void moved(List<String> passengers, String gate);
}
