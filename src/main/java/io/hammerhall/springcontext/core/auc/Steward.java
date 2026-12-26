package io.hammerhall.springcontext.core.auc;

import java.util.Objects;

/**
 * Распорядитель: отвечает за своё место в доме и записывает его выручку в книгу вечера.
 */
public final class Steward {

    private final String place;
    private final EveningBook book;

    /** Распорядитель этого места, который пишет в эту книгу. */
    public Steward(String place, EveningBook book) {
        this.place = Objects.requireNonNull(place, "place");
        this.book = Objects.requireNonNull(book, "book");
    }

    /** В какую книгу он пишет. */
    public EveningBook book() {
        return book;
    }

    /** Записать, что вещь продана за столько. */
    public void sold(Money price) {
        book.add(place, price);
    }
}
