package io.hammerhall.springcontext.core.air;

import java.util.List;

/**
 * Стойка посадки: пассажиры проходят через неё в самолёт.
 */
public interface BoardingDesk {

    /** Посадить пассажира. Он уже сидит в этом рейсе — {@link IllegalStateException}. */
    void board(String flight, String passenger);

    /** Посадить семью — всех сразу. */
    void boardFamily(String flight, List<String> passengers);
}
