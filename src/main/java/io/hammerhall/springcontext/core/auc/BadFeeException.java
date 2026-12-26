package io.hammerhall.springcontext.core.auc;

/**
 * Сбор, с которым дом не открывается: он меньше нуля или больше пятидесяти процентов.
 */
public class BadFeeException extends RuntimeException {

    /** Какой сбор не подошёл, в процентах. */
    public BadFeeException(int percent) {
        super("С таким сбором дом не открывается: " + percent + "%");
    }
}
