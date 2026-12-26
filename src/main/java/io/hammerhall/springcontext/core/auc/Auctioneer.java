package io.hammerhall.springcontext.core.auc;

import java.util.Objects;

/**
 * Аукционист: ведёт торги и называет себя залу.
 */
public class Auctioneer {

    private final String name;

    public Auctioneer(String name) {
        this.name = Objects.requireNonNull(name, "name");
    }

    /** Как его зовут: {@code Ольга Ветрова}. */
    public String name() {
        return name;
    }
}
