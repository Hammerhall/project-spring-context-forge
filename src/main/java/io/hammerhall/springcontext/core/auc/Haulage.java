package io.hammerhall.springcontext.core.auc;

import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/**
 * Стол перевозок: знает всех перевозчиков, с которыми работает дом.
 */
public final class Haulage {

    private final Map<String, Carrier> carriers;

    /** Стол, который знает этих перевозчиков: имя → перевозчик. */
    public Haulage(Map<String, Carrier> carriers) {
        this.carriers = new TreeMap<>(carriers);
    }

    /** Имена перевозчиков по алфавиту. */
    public List<String> names() {
        return List.copyOf(carriers.keySet());
    }

    /** Что сказать покупателю: {@code rapid: Садовая, 8 · подача через 40 мин}. */
    public String offer(String name) {
        Carrier carrier = carriers.get(name);
        if (carrier == null) {
            throw new IllegalArgumentException("С перевозчиком " + name + " дом не работает");
        }
        return name + ": " + carrier.address() + " · подача через " + carrier.pickup().toMinutes() + " мин";
    }
}
