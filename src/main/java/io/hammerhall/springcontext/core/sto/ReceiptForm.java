package io.hammerhall.springcontext.core.sto;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Бланк чека: шапка, строки и подпись внизу. Пишут на нём от руки, стереть написанное нельзя.
 */
public final class ReceiptForm {

    private final List<String> lines = new ArrayList<>();
    private String header = "";
    private String footer = "";

    /** Что напечатано сверху. */
    public ReceiptForm header(String text) {
        header = Objects.requireNonNull(text, "text");
        return this;
    }

    /** Что напечатано внизу. */
    public ReceiptForm footer(String text) {
        footer = Objects.requireNonNull(text, "text");
        return this;
    }

    /** Дописать строку — под теми, что уже есть. */
    public ReceiptForm line(String text) {
        lines.add(Objects.requireNonNull(text, "text"));
        return this;
    }

    /** Чек целиком, строка за строкой: шапка, всё, что дописали, и подпись внизу. */
    public List<String> print() {
        List<String> receipt = new ArrayList<>();
        receipt.add(header);
        receipt.addAll(lines);
        receipt.add(footer);
        receipt.removeIf(String::isEmpty);
        return List.copyOf(receipt);
    }
}
