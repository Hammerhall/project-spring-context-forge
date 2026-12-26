package io.hammerhall.springcontext.core.sto;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Грузовик магазина: помнит, что на нём возили.
 */
public final class Lorry {

    private final String plate;
    private final List<String> trips = new ArrayList<>();

    /** @param plate номер на борту: {@code А 412} */
    public Lorry(String plate) {
        this.plate = Objects.requireNonNull(plate, "plate");
    }

    /** Номер на борту. */
    public String plate() {
        return plate;
    }

    /** Отправить с грузом. */
    public synchronized void send(String cargo) {
        trips.add(Objects.requireNonNull(cargo, "cargo"));
    }

    /** Что на нём возили, по порядку. */
    public synchronized List<String> trips() {
        return List.copyOf(trips);
    }
}
