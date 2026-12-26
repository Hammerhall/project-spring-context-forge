package io.hammerhall.springcontext.core.air;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Билет, каким он хранится у авиакомпании: один на пассажира и рейс. После продажи с ним ещё многое бывает: меняют
 * место, берут багаж, возвращают часть денег.
 */
public final class LiveTicket {

    private final String flight;
    private final String passenger;
    private final List<String> extras = new ArrayList<>();
    private int price;
    private String seat;

    public LiveTicket(String flight, String passenger, int price, String seat) {
        this.flight = flight;
        this.passenger = passenger;
        this.price = price;
        this.seat = seat;
    }

    /** Рейс: {@code SU-20}. */
    public String flight() {
        return flight;
    }

    /** Кто летит. */
    public String passenger() {
        return passenger;
    }

    /** Цена билета в рублях. */
    public int price() {
        return price;
    }

    /** Место в салоне: {@code 12A}. */
    public String seat() {
        return seat;
    }

    /** Что взяли к билету, по порядку: {@code багаж}, {@code обед}. Дописывает сюда только {@link #add}. */
    public List<String> extras() {
        return Collections.unmodifiableList(extras);
    }

    /** Поправить цену. */
    public void reprice(int price) {
        this.price = price;
    }

    /** Пересадить на другое место. */
    public void moveTo(String seat) {
        this.seat = seat;
    }

    /** Взять к билету ещё что-нибудь. */
    public void add(String extra) {
        extras.add(extra);
    }
}
