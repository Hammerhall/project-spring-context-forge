package io.hammerhall.springcontext.core.air;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.springframework.core.convert.converter.Converter;

/**
 * Разборщик частоты: читает запись вроде {@code 118,1 МГц}. После запятой — от одной до трёх цифр.
 */
public class FrequencyReader implements Converter<String, Frequency> {

    private static final Pattern RECORD = Pattern.compile("(\\d{1,4}),(\\d{1,3}) МГц");

    /** Частота, которая так записана. Записано иначе — ошибка. */
    @Override
    public Frequency convert(String text) {
        Matcher parts = RECORD.matcher(text);
        if (!parts.matches()) {
            throw new IllegalArgumentException("Не похоже на частоту: «" + text + "»");
        }
        int megahertz = Integer.parseInt(parts.group(1));
        int rest = Integer.parseInt((parts.group(2) + "00").substring(0, 3));
        return new Frequency(megahertz * 1000 + rest);
    }
}
