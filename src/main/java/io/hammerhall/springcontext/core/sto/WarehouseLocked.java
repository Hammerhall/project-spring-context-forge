package io.hammerhall.springcontext.core.sto;

/** Склад заперт, а ключа нет. */
public class WarehouseLocked extends RuntimeException {

    /**
     * @param message что случилось
     * @param cause   из-за чего; {@code null} — причины нет
     */
    public WarehouseLocked(String message, Throwable cause) {
        super(message, cause);
    }
}
