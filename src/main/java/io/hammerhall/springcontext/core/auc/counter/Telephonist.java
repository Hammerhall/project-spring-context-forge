package io.hammerhall.springcontext.core.auc.counter;

/**
 * Телефонистка: звонит покупателям.
 */
public class Telephonist implements PhoneDesk {

    @Override
    public String ring(String phone, String lot) {
        if (phone == null) {
            throw new IllegalArgumentException("Звонить некуда: " + lot);
        }
        return "Говорили о " + lot;
    }
}
