package io.hammerhall.springcontext.core.auc;

/** Вспышка фотографа: она в доме одна и на каждый снимок собирается с силами. */
public interface Flash {

    /**
     * Снять лот. Метод не возвращается, пока снимок не готов. Не вышло — ошибка: перегорела лампа, упал штатив.
     *
     * @return имя снимка
     */
    String shoot(String lotNumber);
}
