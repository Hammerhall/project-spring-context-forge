package io.hammerhall.springcontext.core.air;

/**
 * Телефон метеослужбы.
 */
public interface MeteoLine {

    /** Спросить сводку погоды. Связь оборвалась — {@link LineDropped}. */
    String report();
}
