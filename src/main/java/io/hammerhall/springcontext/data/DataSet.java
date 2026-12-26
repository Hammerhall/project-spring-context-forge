package io.hammerhall.springcontext.data;

import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.UncheckedIOException;
import java.net.ProxySelector;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.HexFormat;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * Набор данных из выпуска репозитория {@code hammerhall-data} — скачивается один раз,
 * дальше читается с диска.
 *
 * <p><b>Зачем.</b> Данным не место в git, и в выпуск кузницы они не влезают. Они лежат в выпусках GitHub
 * ({@code mov-data-v1}, {@code wld-data-v1}, {@code air-data-v1}), а здесь — только паспорт набора: какие файлы,
 * какого размера, с какой контрольной суммой ({@code /data/<набор>.files} в ресурсах).
 *
 * <p><b>Файлом или архивом.</b> Полный профиль выпуска лежит файлами — тогда файл качается при первом обращении
 * к нему и только он: задача про аэропорты не тянет билеты. Профиль {@code small} лежит в выпуске одним архивом
 * {@code <версия>-small.tar} (строка {@code @archive} в паспорте) — тогда при первом обращении к любому файлу
 * архив качается целиком, сверяется и распаковывается; каждый файл сверяется со своей строкой паспорта.
 *
 * <p><b>Куда.</b> {@code ~/.hammerhall/data/<набор>/}. Переопределяется свойством
 * {@code -Dhammerhall.data.dir=…} или переменной {@code HAMMERHALL_DATA_DIR}; откуда качать —
 * {@code -Dhammerhall.data.url=…} или {@code HAMMERHALL_DATA_URL} (зеркало, тесты).
 *
 * <p><b>Почему не испортится.</b> Файл (и архив) пишется во временный рядом, сумма SHA-256 считается на
 * лету и сверяется с паспортом; только совпавший файл переименовывается в настоящее имя.
 * Оборвалась связь, закончилось место, подменили файл — настоящего имени у битого файла не будет,
 * при следующем запуске он скачается заново. На диске файл признаётся своим по размеру; полная
 * сверка — {@link #verify(String)}.
 *
 * <p><b>Если выпуск обновился.</b> Линия данных дописывает в выпуск новые таблицы, и архив профиля под тем же
 * тегом становится другим (так было 08.12 и 11.12.2026: «Кино» и «Мир»). Тогда сумма архива с паспортом не сходится,
 * но это не повод отказывать: доверие — к суммам файлов паспорта, а не архива. Архив распаковывается, каждый файл
 * паспорта сверяется со своей строкой; все сошлись — работаем дальше и говорим, что кузницу стоит обновить. Не сошёлся
 * или пропал хоть один файл паспорта — отказ: данные задач в выпуске другие, нужна новая кузница
 * ({@link PassportMismatch}). Архив больше паспортного в 32 раза (и больше 1 ГБ) не качается.
 *
 * <p>Класс не знает ни про авиа, ни про Stream Forge — только про выпуск и паспорт. Им может
 * пользоваться любая кузница, которой нужны те же данные.
 */
public final class DataSet {

    /** Выпуски открытых наборов данных Hammerhall. */
    public static final String DEFAULT_URL = "https://github.com/Hammerhall/hammerhall-data/releases/download/";

    /** Во сколько раз архив выпуска может быть больше паспортного (но не меньше 1 ГБ), прежде чем загрузка встанет. */
    static final int ARCHIVE_GROWTH = 32;

    /**
     * Файл из выпуска не совпал с паспортом кузницы или пропал из архива: данные задач в выпуске другие, чем знает
     * кузница (или файл скачался не целиком). Помогает обновить кузницу, а не «проверить интернет».
     */
    public static final class PassportMismatch extends IOException {
        PassportMismatch(String message) {
            super(message);
        }
    }

    private final String version;
    private final Map<String, FileInfo> files;
    private final Archive archive;
    private final URI baseUrl;
    private final Path dir;

    /** Файл набора по паспорту: имя, размер в байтах, SHA-256 файла, число строк данных. */
    public record FileInfo(String name, long bytes, String sha256, long rows) {
        public FileInfo {
            Objects.requireNonNull(name, "name");
            Objects.requireNonNull(sha256, "sha256");
        }
    }

    /**
     * Архив профиля в выпуске: путь от адреса выпусков ({@code air-data-v1/air-data-v1-small.tar}), размер и
     * SHA-256 архива. Внутри — папка профиля с файлами; берутся файлы с именами из паспорта.
     */
    public record Archive(String path, long bytes, String sha256) {
        public Archive {
            Objects.requireNonNull(path, "path");
            Objects.requireNonNull(sha256, "sha256");
        }

        String fileName() {
            return path.substring(path.lastIndexOf('/') + 1);
        }
    }

    private record Passport(List<FileInfo> files, Archive archive) {
    }

    private DataSet(String version, List<FileInfo> files, Archive archive, URI baseUrl, Path dir) {
        this.version = Objects.requireNonNull(version, "version");
        this.archive = archive;
        Map<String, FileInfo> byName = new LinkedHashMap<>();
        for (FileInfo f : files) {
            byName.put(f.name(), f);
        }
        this.files = Map.copyOf(byName);
        this.baseUrl = Objects.requireNonNull(baseUrl, "baseUrl");
        this.dir = Objects.requireNonNull(dir, "dir");
    }

    /**
     * Набор по имени паспорта: паспорт — из ресурса {@code /data/<набор>.files} ({@code air-data-v1-small}),
     * папка и адрес — из настроек (см. описание класса).
     */
    public static DataSet of(String version) {
        String base = setting("hammerhall.data.url", "HAMMERHALL_DATA_URL", DEFAULT_URL);
        String root = setting("hammerhall.data.dir", "HAMMERHALL_DATA_DIR",
                Path.of(System.getProperty("user.home"), ".hammerhall", "data").toString());
        Passport passport = readPassport(version);
        return new DataSet(version, passport.files(), passport.archive(),
                URI.create(base.endsWith("/") ? base : base + "/"), Path.of(root).resolve(version));
    }

    /**
     * Набор с явным паспортом, адресом и папкой — для тестов и зеркал. Обычный путь — {@link #of(String)}.
     *
     * @param baseUrl адрес выпусков; файл качается с {@code baseUrl + версия + "/" + имя}
     */
    public static DataSet of(String version, List<FileInfo> files, URI baseUrl, Path dir) {
        return new DataSet(version, files, null, baseUrl, dir);
    }

    /**
     * Набор из архива с явным паспортом, адресом и папкой — для тестов и зеркал.
     *
     * @param archive архив профиля; качается с {@code baseUrl + archive.path()}
     */
    public static DataSet of(String version, List<FileInfo> files, Archive archive, URI baseUrl, Path dir) {
        return new DataSet(version, files, Objects.requireNonNull(archive, "archive"), baseUrl, dir);
    }

    public String version() {
        return version;
    }

    /** Папка набора на диске. */
    public Path dir() {
        return dir;
    }

    /** Архив профиля, если набор приходит архивом; {@code null} — файлами. */
    public Archive archive() {
        return archive;
    }

    /** Паспорт файла — размер, сумма, число строк. */
    public FileInfo info(String name) {
        FileInfo info = files.get(name);
        if (info == null) {
            throw new IllegalArgumentException("В наборе " + version + " нет файла " + name
                    + "; есть: " + files.keySet());
        }
        return info;
    }

    /**
     * Путь к файлу набора на диске; если файла нет — скачивает и сверяет.
     *
     * @throws IllegalStateException если скачать не удалось — с адресом, по которому файл можно
     *                               взять руками, и папкой, куда его положить
     */
    public synchronized Path file(String name) {
        FileInfo info = info(name);
        Path target = dir.resolve(name);
        try {
            if (present(info)) {
                return target;
            }
            Files.createDirectories(dir);
            if (archive == null) {
                System.out.printf("Набор %s: скачиваю %s (%s) — один раз, дальше он берётся с диска: %s%n",
                        version, info.name(), megabytes(info.bytes()), dir);
                fetch(baseUrl.resolve(version + "/" + info.name()), info.name(), info.bytes(), info.sha256(), target);
                System.out.printf("  %s: готово%n", info.name());
            } else {
                unpack();
            }
            return target;
        } catch (IOException e) {
            throw new IllegalStateException(failure(info, e), e);
        }
    }

    private boolean present(FileInfo info) throws IOException {
        Path path = dir.resolve(info.name());
        return Files.isRegularFile(path) && Files.size(path) == info.bytes();
    }

    /** Полная сверка файла на диске с паспортом: скачивает, если нужно, и считает SHA-256 заново. */
    public boolean verify(String name) {
        Path path = file(name);
        try (InputStream in = Files.newInputStream(path)) {
            MessageDigest digest = sha256();
            byte[] buffer = new byte[1 << 16];
            for (int n; (n = in.read(buffer)) > 0; ) {
                digest.update(buffer, 0, n);
            }
            return HexFormat.of().formatHex(digest.digest()).equals(info(name).sha256());
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    /**
     * Архив профиля: скачать во временный файл, разобрать, файлы паспорта записать каждый через временный со сверкой
     * суммы, архив удалить. Чего из паспорта в архиве не нашлось — ошибка. Сумма архива не сошлась с паспортом —
     * не ошибка (выпуск дописали), если сошлись все файлы паспорта; тогда — совет обновить кузницу.
     */
    private void unpack() throws IOException {
        System.out.printf("Набор %s: скачиваю архив %s (%s) — один раз, дальше файлы берутся с диска: %s%n",
                version, archive.fileName(), megabytes(archive.bytes()), dir);
        Path tar = dir.resolve(archive.fileName() + ".download");
        try {
            boolean same = fetch(baseUrl.resolve(archive.path()), archive.fileName(), archive.bytes(),
                    archive.sha256(), tar, false);
            Map<String, Boolean> found = new LinkedHashMap<>();
            files.keySet().forEach(name -> found.put(name, false));
            try (InputStream in = new BufferedInputStream(Files.newInputStream(tar), 1 << 16)) {
                Tar.read(in, entry -> {
                    String name = entry.name().substring(entry.name().lastIndexOf('/') + 1);
                    FileInfo info = files.get(name);
                    if (info != null) {
                        write(entry.content(), info, dir.resolve(name));
                        found.put(name, true);
                    }
                });
            }
            List<String> missing = found.entrySet().stream().filter(e -> !e.getValue()).map(Map.Entry::getKey)
                    .toList();
            if (!missing.isEmpty()) {
                throw new PassportMismatch("в архиве " + archive.fileName() + " нет файлов " + missing);
            }
            System.out.printf("  %s: распакован, файлов %d%n", archive.fileName(), files.size());
            if (!same) {
                System.out.printf("  %s в выпуске новее паспорта кузницы (%s вместо %s): файлы задач те же, каждый"
                                + " сверен по своей сумме. Обнови кузницу (git pull), когда будет удобно.%n",
                        archive.fileName(), megabytes(Files.size(tar)), megabytes(archive.bytes()));
            }
        } finally {
            Files.deleteIfExists(tar);
        }
    }

    private void fetch(URI url, String label, long bytes, String sha256, Path target) throws IOException {
        fetch(url, label, bytes, sha256, target, true);
    }

    /**
     * Скачать в {@code target} со сверкой с паспортом. {@code strict} — не сошлось с паспортом, значит отказ
     * ({@link PassportMismatch}); иначе файл сохраняется и возвращается {@code false} — для архива профиля, чьи файлы
     * сверяются по одному.
     */
    private boolean fetch(URI url, String label, long bytes, String sha256, Path target, boolean strict)
            throws IOException {
        HttpClient client = HttpClient.newBuilder()
                .followRedirects(HttpClient.Redirect.NORMAL)
                .proxy(ProxySelector.getDefault())
                .connectTimeout(Duration.ofSeconds(30))
                .build();
        HttpResponse<InputStream> response;
        try {
            response = client.send(HttpRequest.newBuilder(url).GET().build(),
                    HttpResponse.BodyHandlers.ofInputStream());
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new IOException("скачивание прервано", e);
        }
        if (response.statusCode() != 200) {
            response.body().close();
            throw new IOException("сервер ответил " + response.statusCode() + " на " + url);
        }
        try (InputStream in = response.body()) {
            return save(in, label, bytes, sha256, target, true, strict);
        }
    }

    private void write(InputStream in, FileInfo info, Path target) throws IOException {
        save(in, info.name(), info.bytes(), info.sha256(), target, false, true);
    }

    /**
     * Поток — во временный файл рядом, со сверкой размера и суммы; совпало — переименовать в {@code target}.
     * Не совпало: {@code strict} — отказ, иначе тоже переименовать и вернуть {@code false}.
     */
    private boolean save(InputStream in, String label, long bytes, String sha256, Path target, boolean progress,
                         boolean strict) throws IOException {
        long limit = strict ? bytes : archiveLimit(bytes);
        Path part = Files.createTempFile(dir, label + ".", ".part");
        try {
            MessageDigest digest = sha256();
            long written = 0;
            int shownPercent = 0;
            try (OutputStream out = Files.newOutputStream(part)) {
                byte[] buffer = new byte[1 << 16];
                for (int n; (n = in.read(buffer)) > 0; ) {
                    out.write(buffer, 0, n);
                    digest.update(buffer, 0, n);
                    written += n;
                    if (written > limit && !strict) {
                        throw new IOException(label + " больше " + megabytes(limit) + " — так выпуск не растёт; "
                                + "загрузка остановлена");
                    }
                    int percent = bytes > 0 ? (int) (written * 100 / bytes) : 100;
                    if (progress && percent >= shownPercent + 10 && percent <= 100 && bytes >= (8L << 20)) {
                        shownPercent = percent - percent % 10;
                        System.out.printf("  %s: %d %%%n", label, shownPercent);
                    }
                }
            }
            String sha = HexFormat.of().formatHex(digest.digest());
            boolean same = written == bytes && sha.equals(sha256);
            if (!same && strict) {
                throw new PassportMismatch(label + " не совпал с паспортом: " + written + " байт вместо " + bytes
                        + ", сумма " + sha);
            }
            try {
                Files.move(part, target, StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
            } catch (AtomicMoveNotSupportedException e) {
                Files.move(part, target, StandardCopyOption.REPLACE_EXISTING);
            }
            return same;
        } finally {
            Files.deleteIfExists(part);
        }
    }

    private String failure(FileInfo info, IOException cause) {
        String reason = "Не удалось получить файл " + info.name() + " набора " + version + ": " + cause.getMessage()
                + ".\n";
        if (cause instanceof PassportMismatch) {
            return reason + "Данные в выпуске не совпали с паспортом кузницы: выпуск обновился, а кузница — ещё нет"
                    + " (или файл скачался не целиком). Обнови кузницу — git pull — и запусти ещё раз.";
        }
        String head = reason + "Проверь интернет и запусти ещё раз. ";
        if (archive != null) {
            return head + "Или скачай архив руками:\n  " + baseUrl.resolve(archive.path()) + "\n"
                    + "и положи файлы из его папки сюда:\n  " + dir;
        }
        return head + "Или скачай файл руками:\n  " + baseUrl.resolve(version + "/" + info.name()) + "\n"
                + "и положи его сюда:\n  " + dir.resolve(info.name());
    }

    /**
     * Паспорт: строки «имя, байт, sha256, строк» через табуляцию; {@code #} — комментарий; строка
     * {@code @archive} — архив профиля: «{@code @archive}, путь от адреса выпусков, байт, sha256».
     */
    private static Passport readPassport(String version) {
        String resource = "/data/" + version + ".files";
        InputStream in = DataSet.class.getResourceAsStream(resource);
        if (in == null) {
            throw new IllegalStateException("Нет паспорта набора в ресурсах: " + resource);
        }
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(in, StandardCharsets.UTF_8))) {
            List<FileInfo> files = new ArrayList<>();
            Archive archive = null;
            for (String line : reader.lines().toList()) {
                if (line.isBlank() || line.startsWith("#")) {
                    continue;
                }
                String[] f = line.split("\t");
                if (f.length != 4) {
                    throw new IllegalStateException("Строка паспорта " + resource + " — не 4 поля: " + line);
                }
                if (f[0].equals("@archive")) {
                    if (archive != null) {
                        throw new IllegalStateException("В паспорте " + resource + " два архива");
                    }
                    archive = new Archive(f[1], Long.parseLong(f[2]), f[3]);
                } else {
                    files.add(new FileInfo(f[0], Long.parseLong(f[1]), f[2], Long.parseLong(f[3])));
                }
            }
            return new Passport(List.copyOf(files), archive);
        } catch (IOException e) {
            throw new UncheckedIOException("Не прочитан паспорт " + resource, e);
        }
    }

    private static String setting(String property, String env, String fallback) {
        String value = System.getProperty(property);
        if (value == null || value.isBlank()) {
            value = System.getenv(env);
        }
        return value == null || value.isBlank() ? fallback : value;
    }

    private static MessageDigest sha256() {
        try {
            return MessageDigest.getInstance("SHA-256");
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException(e);
        }
    }

    /** Предел архива выпуска при загрузке: в {@code ARCHIVE_GROWTH} раз больше паспортного, но не меньше 1 ГБ. */
    static long archiveLimit(long passportBytes) {
        return Math.max(passportBytes * ARCHIVE_GROWTH, 1L << 30);
    }

    private static String megabytes(long bytes) {
        return bytes >= (1L << 20) ? "%.0f МБ".formatted(bytes / 1e6) : "%d КБ".formatted(Math.max(1, bytes / 1000));
    }
}
