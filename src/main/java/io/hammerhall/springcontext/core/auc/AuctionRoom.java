package io.hammerhall.springcontext.core.auc;

import java.util.Objects;

/** Зал для торгов. */
public class AuctionRoom {

    private final String name;
    private final int seats;
    private final Money step;
    private final RoomKeys keys;

    /**
     * @param name  как зал зовут
     * @param seats сколько в нём мест
     * @param step  на сколько в нём поднимают цену
     * @param keys  ключи дома
     */
    public AuctionRoom(String name, int seats, Money step, RoomKeys keys) {
        this.name = Objects.requireNonNull(name, "name");
        this.seats = seats;
        this.step = Objects.requireNonNull(step, "step");
        this.keys = Objects.requireNonNull(keys, "keys");
    }

    public String name() {
        return name;
    }

    public int seats() {
        return seats;
    }

    public Money step() {
        return step;
    }

    /** Отпереть зал. */
    public void unlock() {
        keys.unlock(name);
    }

    /** Запереть зал. */
    public void lock() {
        keys.lock(name);
    }
}
