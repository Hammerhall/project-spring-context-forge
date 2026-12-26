package io.hammerhall.springcontext.core.air;

import java.util.Objects;

/**
 * Справочная гостиниц: отвечает по книге стран, которую ей дали.
 */
public final class HotelDesk {

    private final CountryBook book;

    public HotelDesk(CountryBook book) {
        this.book = Objects.requireNonNull(book, "book");
    }

    /** Ответ справочной: {@code Япония: гостиниц — 9}. Страны нет в книге — {@link IllegalArgumentException}. */
    public String answer(String country) {
        return country + ": гостиниц — " + book.page(country).hotels();
    }
}
