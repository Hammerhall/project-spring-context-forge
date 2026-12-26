package io.hammerhall.springcontext.core.sto;

/** Служба, которая занимается бумагами. */
public interface Paperwork {

    /** Подписать. */
    String sign(String paper);

    /** Сжечь. */
    String burn(String paper);
}
