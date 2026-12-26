package io.hammerhall.springcontext.core.sto;

/** Отвод от телефонной линии. */
public interface CallTap {

    /**
     * Та же служба, но о каждом звонке в неё сначала узнаёт {@code ring}, а потом она отвечает как обычно.
     *
     * @param service служба, готовая к работе
     * @param ring    что сделать, когда звонят
     */
    Object on(Object service, Runnable ring);
}
