package io.hammerhall.springcontext.data;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

/**
 * Чтение архива {@code .tar} потоком — в JDK своего нет. Ровно столько, сколько нужно архивам профилей
 * {@code hammerhall-data} ({@code <версия>-small.tar}): заголовки ustar и GNU, обычные файлы и папки, длинное имя
 * GNU ({@code L}); расширенные заголовки pax ({@code x}, {@code g}) пропускаются. Архив не распаковывается на диск
 * сам: каждый файл отдаётся потоком, и что с ним делать, решает вызывающий ({@link DataSet} пишет нужные и сверяет
 * сумму).
 */
final class Tar {

    private static final int BLOCK = 512;

    private Tar() {
    }

    /** Файл архива: имя (с папками, как в архиве), размер и поток его содержимого. */
    interface Entry {
        String name();

        long size();

        /** Содержимое файла; читать до конца не обязательно — остаток пропустит {@link #read}. */
        InputStream content();
    }

    @FunctionalInterface
    interface Visitor {
        void file(Entry entry) throws IOException;
    }

    /** Обходит обычные файлы архива по порядку. Поток {@code in} не закрывает. */
    static void read(InputStream in, Visitor visitor) throws IOException {
        byte[] header = new byte[BLOCK];
        String longName = null;
        while (true) {
            if (!readBlock(in, header)) {
                return;
            }
            if (isZero(header)) {
                return;
            }
            String name = text(header, 0, 100);
            String prefix = text(header, 345, 155);
            if (!prefix.isEmpty() && ustar(header)) {
                name = prefix + "/" + name;
            }
            if (longName != null) {
                name = longName;
                longName = null;
            }
            long size = size(header);
            char type = (char) header[156];
            if (type == 'L') {
                byte[] raw = new byte[Math.toIntExact(size)];
                readFully(in, raw);
                skip(in, padding(size));
                longName = text(raw, 0, raw.length);
                continue;
            }
            if (type != '0' && type != '\0') {
                skip(in, size + padding(size));
                continue;
            }
            Bounded content = new Bounded(in, size);
            String entryName = name;
            visitor.file(new Entry() {
                @Override
                public String name() {
                    return entryName;
                }

                @Override
                public long size() {
                    return size;
                }

                @Override
                public InputStream content() {
                    return content;
                }
            });
            skip(in, content.remaining + padding(size));
        }
    }

    private static boolean ustar(byte[] header) {
        return text(header, 257, 6).startsWith("ustar");
    }

    private static long size(byte[] header) throws IOException {
        if ((header[124] & 0x80) != 0) {
            long value = 0;
            for (int i = 125; i < 136; i++) {
                value = (value << 8) | (header[i] & 0xff);
            }
            return value;
        }
        String octal = text(header, 124, 12).trim();
        if (octal.isEmpty()) {
            return 0;
        }
        try {
            return Long.parseLong(octal, 8);
        } catch (NumberFormatException e) {
            throw new IOException("архив повреждён: размер «" + octal + "» не восьмеричное число", e);
        }
    }

    private static long padding(long size) {
        return (BLOCK - size % BLOCK) % BLOCK;
    }

    private static String text(byte[] bytes, int from, int length) {
        int end = from;
        while (end < from + length && bytes[end] != 0) {
            end++;
        }
        return new String(bytes, from, end - from, StandardCharsets.UTF_8);
    }

    private static boolean isZero(byte[] block) {
        for (byte b : block) {
            if (b != 0) {
                return false;
            }
        }
        return true;
    }

    /** Блок целиком; {@code false} — архив кончился ровно на границе блока (без двух нулевых блоков). */
    private static boolean readBlock(InputStream in, byte[] block) throws IOException {
        int read = in.readNBytes(block, 0, BLOCK);
        if (read == 0) {
            return false;
        }
        if (read < BLOCK) {
            throw new EOFException("архив оборван: заголовок неполный");
        }
        return true;
    }

    private static void readFully(InputStream in, byte[] bytes) throws IOException {
        if (in.readNBytes(bytes, 0, bytes.length) < bytes.length) {
            throw new EOFException("архив оборван");
        }
    }

    private static void skip(InputStream in, long count) throws IOException {
        try {
            in.skipNBytes(count);
        } catch (EOFException e) {
            throw new EOFException("архив оборван");
        }
    }

    /** Окно на содержимое одного файла: не даёт вычитать больше его размера и помнит, сколько осталось. */
    private static final class Bounded extends InputStream {
        private final InputStream in;
        private long remaining;

        Bounded(InputStream in, long size) {
            this.in = in;
            this.remaining = size;
        }

        @Override
        public int read() throws IOException {
            if (remaining == 0) {
                return -1;
            }
            int b = in.read();
            if (b < 0) {
                throw new EOFException("архив оборван");
            }
            remaining--;
            return b;
        }

        @Override
        public int read(byte[] buffer, int offset, int length) throws IOException {
            if (remaining == 0) {
                return -1;
            }
            int n = in.read(buffer, offset, (int) Math.min(length, remaining));
            if (n < 0) {
                throw new EOFException("архив оборван");
            }
            remaining -= n;
            return n;
        }

        @Override
        public void close() {
            // поток архива закрывает тот, кто его открыл
        }
    }
}
