package io.hammerhall.springcontext.core.auc;

/**
 * Самовар: стоит в буфете и греется, пока велят.
 */
public class Samovar {

    /** Греть до этого часа; ответ — что написать на табличке. */
    public String heatUntil(String hour) {
        return "самовар до " + hour;
    }
}
