package io.hammerhall.springcontext.core.auc;

import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.zip.CRC32;

/**
 * Конверт для тайного слова: {@code ENC(…)}. Запечатывают и вскрывают его одним и тем же ключом. Внутри, кроме слова, лежит
 * отметка: по ней видно, что ключ тот и бумагу не порвали.
 */
public final class Envelope {

    private static final String OPENS = "ENC(";
    private static final String CLOSES = ")";
    private static final int MARK = 8;

    private Envelope() {
    }

    /** Конверт ли это: вся строка, от первого знака до последнего. */
    public static boolean is(String text) {
        return text.startsWith(OPENS) && text.endsWith(CLOSES);
    }

    /** Запечатать слово. */
    public static String seal(String key, String word) {
        byte[] inside = (mark(word) + word).getBytes(StandardCharsets.UTF_8);
        return OPENS + Base64.getEncoder().encodeToString(mix(key, inside)) + CLOSES;
    }

    /**
     * Вскрыть конверт и прочесть слово.
     *
     * @throws IllegalArgumentException это не конверт, ключ от него другой или бумага испорчена
     */
    public static String open(String key, String envelope) {
        if (!is(envelope)) {
            throw new IllegalArgumentException("Это не конверт");
        }
        byte[] inside;
        try {
            inside = Base64.getDecoder().decode(envelope.substring(OPENS.length(), envelope.length() - CLOSES.length()));
        } catch (IllegalArgumentException torn) {
            throw new IllegalArgumentException("Конверт испорчен");
        }
        String text = new String(mix(key, inside), StandardCharsets.UTF_8);
        if (text.length() < MARK || !mark(text.substring(MARK)).equals(text.substring(0, MARK))) {
            throw new IllegalArgumentException("Конверт не вскрыть: чужой ключ или испорчен");
        }
        return text.substring(MARK);
    }

    private static byte[] mix(String key, byte[] text) {
        byte[] with = key.getBytes(StandardCharsets.UTF_8);
        if (with.length == 0) {
            throw new IllegalArgumentException("Ключ пустой");
        }
        byte[] mixed = new byte[text.length];
        for (int i = 0; i < text.length; i++) {
            mixed[i] = (byte) (text[i] ^ with[i % with.length] ^ (i * 31));
        }
        return mixed;
    }

    private static String mark(String word) {
        CRC32 sum = new CRC32();
        sum.update(word.getBytes(StandardCharsets.UTF_8));
        return String.format("%08x", sum.getValue());
    }
}
