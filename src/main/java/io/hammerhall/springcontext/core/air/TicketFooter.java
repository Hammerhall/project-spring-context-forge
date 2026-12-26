package io.hammerhall.springcontext.core.air;

import java.util.ArrayList;
import java.util.List;

/**
 * Низ билета: телефон, приписки и сколько экземпляров печатать.
 */
public final class TicketFooter {

    private final String phone;
    private final List<String> notes;
    private final int copies;

    /**
     * @param phone  телефон; {@code null} — строки с телефоном на билете нет
     * @param notes  приписки, каждая — своей строкой; пусто — приписок нет
     * @param copies сколько экземпляров печатать
     */
    public TicketFooter(String phone, List<String> notes, int copies) {
        this.phone = phone;
        this.notes = List.copyOf(notes);
        this.copies = copies;
    }

    /** Строки внизу билета — сверху вниз. */
    public List<String> lines() {
        List<String> lines = new ArrayList<>();
        if (phone != null) {
            lines.add("Телефон: " + phone);
        }
        lines.addAll(notes);
        return lines;
    }

    /** Сколько экземпляров печатать. */
    public int copies() {
        return copies;
    }
}
