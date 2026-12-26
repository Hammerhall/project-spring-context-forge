package io.hammerhall.springcontext.core.air;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Штурман: прокладывает курс и подробно пишет об этом в журнал приложения — под именем {@code flight.navigation}.
 */
public final class Navigator {

    private static final Logger LOG = LoggerFactory.getLogger("flight.navigation");

    /** Проложить курс рейса через точку маршрута. */
    public void plot(String flight, String waypoint) {
        LOG.debug("{}: ветер учтён, поправка внесена", flight);
        LOG.info("{}: курс на {}", flight, waypoint);
    }

    /** Точка маршрута закрыта. */
    public void closed(String flight, String waypoint) {
        LOG.warn("{}: {} закрыта, ищем обход", flight, waypoint);
    }
}
