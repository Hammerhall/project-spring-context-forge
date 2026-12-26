package io.hammerhall.springcontext.core.auc;

/** Позолотчик: рамы и канделябры. Мерку не снимает, золото кладёт на глаз. */
public class Gilder implements Craftsman {

    @Override
    public String repair(String thing) {
        return thing + ": золото положил";
    }
}
