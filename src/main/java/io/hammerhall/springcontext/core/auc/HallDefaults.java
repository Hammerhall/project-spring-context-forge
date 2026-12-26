package io.hammerhall.springcontext.core.auc;

/** Как обставлен зал: стулья, номерки для гостей и ковёр. */
public interface HallDefaults {

    /** Сколько в зале стульев. */
    int chairs();

    /** Сколько номерков раздают гостям. */
    int paddles();

    /** Какого цвета ковёр. */
    String carpet();
}
