package io.hammerhall.springcontext.core.air;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Бригада уборки: приводит салон в порядок между рейсами.
 */
public class CleaningCrew {

    private final String name;
    private final List<String> cleaned = new ArrayList<>();

    /**
     * @param name как называют бригаду: «дальняя»
     */
    public CleaningCrew(String name) {
        this.name = Objects.requireNonNull(name, "name");
    }

    /** Как называют бригаду. */
    public String name() {
        return name;
    }

    /** Убрать салон этого борта: {@code RA-73501}. */
    public synchronized void clean(String board) {
        cleaned.add(board);
    }

    /** Какие борта бригада уже убрала, по порядку. */
    public synchronized List<String> cleaned() {
        return List.copyOf(cleaned);
    }
}
