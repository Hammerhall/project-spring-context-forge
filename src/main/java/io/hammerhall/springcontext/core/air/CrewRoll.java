package io.hammerhall.springcontext.core.air;

import java.util.ArrayList;
import java.util.List;

/**
 * Лист явки: каждая служба рейса отмечается в нём, как только появилась.
 */
public final class CrewRoll {

    private final List<String> present = new ArrayList<>();

    /** Отметиться. */
    public synchronized void arrived(String service) {
        present.add(service);
    }

    /** Кто отметился к этой минуте — по порядку. */
    public synchronized List<String> present() {
        return List.copyOf(present);
    }
}
