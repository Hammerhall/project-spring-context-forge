package io.hammerhall.springcontext.core.sto;

/** Поставщик не отвечает. */
public class SupplierSilent extends RuntimeException {

    /**
     * @param message что случилось
     * @param cause   из-за чего; {@code null} — причины нет
     */
    public SupplierSilent(String message, Throwable cause) {
        super(message, cause);
    }
}
