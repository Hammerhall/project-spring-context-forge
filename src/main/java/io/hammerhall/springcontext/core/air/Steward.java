package io.hammerhall.springcontext.core.air;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Бортпроводник: пишет в журнал приложения обо всём, что делает в салоне, — под именем {@code flight.cabin}.
 */
public final class Steward {

    private static final Logger LOG = LoggerFactory.getLogger("flight.cabin");

    /** Разнести напитки по салону. */
    public void serve(String flight, int cups) {
        LOG.debug("{}: тележка выехала", flight);
        LOG.info("{}: разнесли стаканов: {}", flight, cups);
    }

    /** Пассажиру стало плохо. */
    public void callDoctor(String flight, String seat) {
        LOG.warn("{}: нужен врач, место {}", flight, seat);
    }
}
