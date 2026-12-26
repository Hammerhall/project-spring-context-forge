package io.hammerhall.springcontext.core.sto;

/**
 * Почта магазина: относит письмо о скидках по адресу. На каждый адрес уходит время.
 */
public interface PromoMail {

    /** Отнести письмо и дождаться, что его приняли. */
    void deliver(String address);
}
