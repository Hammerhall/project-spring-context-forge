package io.hammerhall.springcontext.core.air;

import java.util.ArrayList;
import java.util.List;

/**
 * Лётный тренажёр: кабина настоящего размера, только никуда не летит.
 */
public final class FlightSim {

    private final String model;
    private final List<String> parts = new ArrayList<>();

    /** @param model модель самолёта: {@code A320} */
    public FlightSim(String model) {
        this.model = model;
    }

    /** Поставить деталь: {@code штурвал № 41}. */
    public void mount(String part) {
        parts.add(part);
    }

    public String model() {
        return model;
    }

    /** Что уже стоит на месте — по порядку сборки. */
    public List<String> parts() {
        return List.copyOf(parts);
    }
}
