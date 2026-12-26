package io.hammerhall.springcontext.data;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashSet;
import java.util.List;
import java.util.Spliterator;
import java.util.Spliterators;
import java.util.function.Consumer;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;
import java.util.zip.GZIPInputStream;

/**
 * Чтение таблицы TSV.gz потоком: строка за строкой, без загрузки файла в память.
 *
 * <p>Формат наборов {@code hammerhall-data}: UTF-8, разделитель — табуляция, первая строка —
 * заголовок, пустое поле — NULL, файл сжат gzip.
 *
 * <p>Колонки берутся по именам из заголовка файла. Нужные колонки отдаются в том порядке, в каком
 * их просили; колонки, которых не просили, пропускаются — новый выпуск набора может дописать
 * колонку, и старый загрузчик её просто не заметит. Нужной колонки нет — падение сразу, с понятным
 * текстом, а не странные значения в задаче. Число полей в каждой строке сверяется с заголовком.
 *
 * <p>Поток закрывает файл сам, когда строки кончились. Если поток бросили на полпути
 * ({@code findFirst}, {@code limit}), файл закроется по {@code close()} — то есть в
 * {@code try (var rows = …)}; без него — когда до объекта доберётся сборщик мусора.
 */
public final class Tsv {

    private Tsv() {
    }

    /**
     * Строки таблицы — массивы полей в порядке {@code columns}; пустое поле — пустая строка.
     *
     * @param file    файл {@code .tsv.gz}
     * @param columns нужные колонки, по именам заголовка; лишние колонки файла пропускаются
     */
    public static Stream<String[]> rows(Path file, List<String> columns) {
        BufferedReader reader;
        try {
            reader = new BufferedReader(new InputStreamReader(
                    new GZIPInputStream(Files.newInputStream(file), 1 << 16), StandardCharsets.UTF_8), 1 << 16);
        } catch (IOException e) {
            throw new UncheckedIOException("Не открыть " + file, e);
        }
        List<String> header;
        int[] picks;
        try {
            String first = reader.readLine();
            header = first == null ? List.of() : List.of(first.split("\t", -1));
            picks = picks(file, header, columns);
        } catch (IOException | RuntimeException e) {
            closeQuietly(reader);
            if (e instanceof IOException io) {
                throw new UncheckedIOException("Не прочитать заголовок " + file, io);
            }
            throw (RuntimeException) e;
        }
        int width = header.size();
        Spliterator<String[]> lines = new Spliterators.AbstractSpliterator<>(Long.MAX_VALUE,
                Spliterator.ORDERED | Spliterator.NONNULL) {
            private boolean done;

            @Override
            public boolean tryAdvance(Consumer<? super String[]> action) {
                if (done) {
                    return false;
                }
                String line;
                try {
                    line = reader.readLine();
                } catch (IOException e) {
                    done = true;
                    closeQuietly(reader);
                    throw new UncheckedIOException("Ошибка чтения " + file, e);
                }
                if (line == null) {
                    done = true;
                    closeQuietly(reader);
                    return false;
                }
                String[] fields = line.split("\t", -1);
                if (fields.length != width) {
                    throw new IllegalStateException("В " + file.getFileName() + " строка из " + fields.length
                            + " полей вместо " + width + ": " + line);
                }
                action.accept(picks == null ? fields : pick(fields, picks));
                return true;
            }
        };
        return StreamSupport.stream(lines, false).onClose(() -> closeQuietly(reader));
    }

    /**
     * Номера нужных колонок в заголовке файла; {@code null} — заголовок ровно такой, как просили,
     * и строку можно отдавать как есть.
     */
    private static int[] picks(Path file, List<String> header, List<String> columns) {
        if (header.equals(columns)) {
            return null;
        }
        if (new HashSet<>(header).size() != header.size()) {
            throw new IllegalStateException("Заголовок " + file.getFileName() + " с повторами: " + header);
        }
        List<String> missing = columns.stream().filter(column -> !header.contains(column)).toList();
        if (!missing.isEmpty()) {
            throw new IllegalStateException("Заголовок " + file.getFileName() + " без колонок " + missing
                    + ": есть " + header);
        }
        return columns.stream().mapToInt(header::indexOf).toArray();
    }

    private static String[] pick(String[] fields, int[] picks) {
        String[] result = new String[picks.length];
        for (int i = 0; i < picks.length; i++) {
            result[i] = fields[picks[i]];
        }
        return result;
    }

    private static void closeQuietly(BufferedReader reader) {
        try {
            reader.close();
        } catch (IOException ignored) {
            // закрываем при выходе — ошибка закрытия ничего уже не меняет
        }
    }
}
