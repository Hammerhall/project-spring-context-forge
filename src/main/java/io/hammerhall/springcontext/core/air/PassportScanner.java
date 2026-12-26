package io.hammerhall.springcontext.core.air;

/**
 * Сканер паспортов в терминале: принимает снимок страницы, если файл не слишком велик.
 */
public final class PassportScanner {

    private final long maxBytes;

    /**
     * @param maxBytes самый большой снимок, который сканер ещё принимает, байты
     */
    public PassportScanner(long maxBytes) {
        if (maxBytes <= 0) {
            throw new IllegalArgumentException("Предел снимка — больше нуля: " + maxBytes);
        }
        this.maxBytes = maxBytes;
    }

    /** Самый большой снимок, байты. */
    public long maxBytes() {
        return maxBytes;
    }

    /** Примет ли сканер снимок такого размера, байты. */
    public boolean accepts(long bytes) {
        return bytes <= maxBytes;
    }
}
