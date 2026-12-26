package io.hammerhall.springcontext.core.sto;

/**
 * Торговый зал глазами покупателя: какой сегодня режим и что написано у входа.
 *
 * @param mode   режим: «учебный» или «настоящий»
 * @param notice объявление у входа
 */
public record Showroom(String mode, String notice) {

    /** Строка у входа. */
    public String line() {
        return "Режим " + mode + ". " + notice;
    }
}
