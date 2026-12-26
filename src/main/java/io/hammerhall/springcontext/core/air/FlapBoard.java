package io.hammerhall.springcontext.core.air;

import java.util.List;

/**
 * Перекидное табло вылетов: то самое, которое шелестит.
 */
public interface FlapBoard {

    /** Рейсы на табло, сверху вниз: {@code SU1402}. */
    List<String> departures();
}
