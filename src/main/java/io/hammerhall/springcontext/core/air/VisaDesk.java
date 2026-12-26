package io.hammerhall.springcontext.core.air;

import java.util.Objects;

/**
 * Справочная виз: отвечает по книге стран, которую ей дали.
 */
public final class VisaDesk {

    private final CountryBook book;

    public VisaDesk(CountryBook book) {
        this.book = Objects.requireNonNull(book, "book");
    }

    /** Ответ справочной: {@code Япония: визы — окно 2}. Страны нет в книге — {@link IllegalArgumentException}. */
    public String answer(String country) {
        return country + ": визы — окно " + book.page(country).visaWindow();
    }
}
