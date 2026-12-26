package io.hammerhall.springcontext.core.sto;

import java.util.Objects;

/**
 * Книга.
 *
 * @param title как называется
 */
public record Book(String title) {

    public Book {
        Objects.requireNonNull(title, "title");
    }
}
