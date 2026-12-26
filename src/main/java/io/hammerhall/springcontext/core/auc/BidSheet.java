package io.hammerhall.springcontext.core.auc;

import java.util.ArrayList;
import java.util.List;

/**
 * Лист ставки: у каждого свой номер, на нём записано, что называл участник.
 */
public class BidSheet {

    private final int number;
    private final List<String> lines = new ArrayList<>();

    /** Чистый лист с этим номером. */
    public BidSheet(int number) {
        this.number = number;
    }

    /** Номер листа. */
    public int number() {
        return number;
    }

    /** Записать строку. */
    public void write(String line) {
        lines.add(line);
    }

    /** Что на нём записано, по порядку. */
    public List<String> lines() {
        return List.copyOf(lines);
    }
}
