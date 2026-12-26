package io.hammerhall.springcontext.core.sto;

import java.util.List;

/** Части ждут друг друга по кругу, и подключить их нельзя. */
public class SupplyCircle extends RuntimeException {

    private final transient List<String> parts;

    public SupplyCircle(List<String> parts) {
        super("Круг: " + String.join(" → ", parts));
        this.parts = List.copyOf(parts);
    }

    /** Кто стоит в круге. */
    public List<String> parts() {
        return parts;
    }
}
