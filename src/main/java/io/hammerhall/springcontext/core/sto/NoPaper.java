package io.hammerhall.springcontext.core.sto;

import java.util.Objects;

/**
 * В кассе нет чековой ленты. Без чека торговать нельзя, поэтому касса отказывается работать.
 */
public final class NoPaper extends RuntimeException {

    private final String till;
    private final int width;

    /**
     * @param till  какая касса: {@code till-2}
     * @param width какой ширины нужна лента, в миллиметрах
     */
    public NoPaper(String till, int width) {
        super("Printer error 0x1F: till=" + till + ", roll=null, width=" + width);
        this.till = Objects.requireNonNull(till, "till");
        this.width = width;
    }

    /** Какая касса. */
    public String till() {
        return till;
    }

    /** Какой ширины лента ей нужна, в миллиметрах. */
    public int width() {
        return width;
    }
}
