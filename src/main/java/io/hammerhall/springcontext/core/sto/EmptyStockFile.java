package io.hammerhall.springcontext.core.sto;

/** Файл с остатками пришёл пустым. */
public class EmptyStockFile extends RuntimeException {

    /**
     * @param message что случилось
     * @param cause   из-за чего; {@code null} — причины нет
     */
    public EmptyStockFile(String message, Throwable cause) {
        super(message, cause);
    }
}
