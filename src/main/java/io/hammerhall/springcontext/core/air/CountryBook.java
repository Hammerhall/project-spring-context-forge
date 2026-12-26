package io.hammerhall.springcontext.core.air;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Книга стран: что справочные авиакомпании знают о каждой стране, куда она летает. Страны вписывают, когда открывают
 * новое направление.
 */
public final class CountryBook {

    private static final List<Country> TODAY = List.of(
            new Country("Индия", 14, 1),
            new Country("Непал", 3, 1),
            new Country("Китай", 21, 2),
            new Country("Япония", 9, 2));

    private final Map<String, Country> pages = new LinkedHashMap<>();

    public CountryBook(List<Country> countries) {
        countries.forEach(this::enter);
    }

    /** Книга на сегодня: Индия, Непал, Китай, Япония. Каждый вызов — <b>новая</b> книга с теми же странами. */
    public static CountryBook today() {
        return new CountryBook(TODAY);
    }

    /** Вписать страну; была вписана — страница меняется на новую. */
    public synchronized void enter(Country country) {
        pages.put(country.name(), country);
    }

    /** Страница страны; нет такой в книге — {@link IllegalArgumentException}. */
    public synchronized Country page(String name) {
        Country country = pages.get(name);
        if (country == null) {
            throw new IllegalArgumentException("в книге нет страны " + name);
        }
        return country;
    }
}
