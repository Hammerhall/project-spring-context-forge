package io.hammerhall.springcontext.core.air;

/** Справочная: полки с карточками, на каждой карточке код и ответ. */
public interface ReferenceRoom {

    /** Что написано на карточке с этим кодом; такой карточки на полке нет — {@code null}. */
    String find(String shelf, String code);
}
