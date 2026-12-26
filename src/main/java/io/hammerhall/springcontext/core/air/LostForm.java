package io.hammerhall.springcontext.core.air;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Бланк бюро находок: пассажир пишет в него, что потерял. Новый бланк пуст.
 */
public class LostForm {

    private final int number;
    private final List<String> lines = new ArrayList<>();

    /**
     * @param number номер бланка
     */
    public LostForm(int number) {
        this.number = number;
    }

    /** Номер бланка. */
    public int number() {
        return number;
    }

    /** Вписать строку: «синий зонт». */
    public void write(String line) {
        lines.add(Objects.requireNonNull(line, "line"));
    }

    /** Что вписано, по порядку. */
    public List<String> lines() {
        return List.copyOf(lines);
    }
}
