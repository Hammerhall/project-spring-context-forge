package io.hammerhall.springcontext.core.air;

/**
 * Табло, которое ставит сеть: одинаковое во всех аэропортах.
 */
public final class NetPanel implements HallPanel {

    @Override
    public String text() {
        return "Вылеты";
    }
}
