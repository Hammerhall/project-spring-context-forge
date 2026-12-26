package io.hammerhall.springcontext.core.auc;

import java.util.Objects;
import java.util.function.Consumer;

/**
 * Швейцар у двери дома: здоровается с гостями. Поздоровался — значит, можно входить.
 */
public final class Doorman {

    private final Consumer<String> street;

    /** Швейцар, которого слышит улица: каждое его слово уходит в {@code street}. */
    public Doorman(Consumer<String> street) {
        this.street = Objects.requireNonNull(street, "street");
    }

    /** Поздороваться: {@code Добрый вечер! Дом открыт}. */
    public void greet() {
        street.accept("Добрый вечер! Дом открыт");
    }
}
