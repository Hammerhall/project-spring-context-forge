package io.hammerhall.springcontext.core.sto;

/** То, на что можно поставить пломбу. */
public interface Sealable {

    /** Опломбировать: кто ставит пломбу, того имя на ней и будет. */
    void seal(String who);

    /** Вскрыть: пломба снята. */
    void unseal();

    /** Чья пломба стоит; пломбы нет — пустая строка. */
    String sealedBy();
}
