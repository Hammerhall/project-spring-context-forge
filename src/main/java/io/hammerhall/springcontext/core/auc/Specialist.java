package io.hammerhall.springcontext.core.auc;

/**
 * Специалист по вещам одного рода: часам, гравюрам, фарфору.
 */
public interface Specialist {

    /** Знает ли он толк в такой вещи. */
    boolean knows(Lot lot);

    /** Заключение о вещи, в которой он знает толк: {@code механизм родной, стекло меняли}. */
    String opinion(Lot lot);
}
