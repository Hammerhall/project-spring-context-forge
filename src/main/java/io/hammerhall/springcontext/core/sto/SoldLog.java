package io.hammerhall.springcontext.core.sto;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/** Лист продаж: что магазин продал за смену. */
public final class SoldLog {

    private final List<String> lines = new ArrayList<>();

    /** Записать продажу. */
    public synchronized void write(String line) {
        lines.add(Objects.requireNonNull(line, "line"));
    }

    /** Что на листе — по порядку. */
    public synchronized List<String> lines() {
        return List.copyOf(lines);
    }

    /** Сдать смену: отдать исписанный лист и взять чистый. */
    public synchronized List<String> handOver() {
        List<String> sheet = List.copyOf(lines);
        lines.clear();
        return sheet;
    }
}
