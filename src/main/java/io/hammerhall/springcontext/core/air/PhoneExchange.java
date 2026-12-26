package io.hammerhall.springcontext.core.air;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.BiConsumer;

/**
 * Телефонная станция аэропорта: через неё звонят пассажирам. Кто подключился к станции, слышит каждый звонок.
 */
public final class PhoneExchange {

    private final List<BiConsumer<String, String>> listeners = new CopyOnWriteArrayList<>();

    /** Подключиться: дальше о каждом звонке сюда приходят пассажир и слова, которые ему сказали. */
    public void listen(BiConsumer<String, String> listener) {
        listeners.add(listener);
    }

    /** Позвонить пассажиру. Разговор окончен, когда его услышали все, кто подключился. */
    public void call(String passenger, String words) {
        listeners.forEach(listener -> listener.accept(passenger, words));
    }
}
