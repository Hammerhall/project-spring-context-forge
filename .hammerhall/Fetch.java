/*
 * Загрузка клиента Hammerhall для hammerhall.bat — скачать jar релиза и сверить сумму (10.12.2026).
 *
 * Запуск (его делает hammerhall.bat, руками не нужно):
 *     java Fetch.java <адрес jar> <куда положить jar>
 *
 * Что делает — то же, что обёртка для bash (hammerhall):
 *   1. скачивает jar во временный файл <jar>.part — оборвётся связь на середине, останется мусор
 *      с временным именем, а не битый jar под правильным;
 *   2. скачивает <адрес jar>.sha256 — одна строка формата sha256sum (64 знака, пробелы, имя файла);
 *   3. считает SHA-256 скачанного и сравнивает; не сошлось — временный файл удаляется;
 *   4. сошлось — временный файл получает настоящее имя.
 *
 * Коды выхода (их разбирает hammerhall.bat): 0 — готово; 2 — не скачался jar; 4 — не скачалась сумма;
 * 3 — сумма не сошлась, файл удалён; 1 — неверный вызов.
 *
 * Почему на Java. Java у того, кто решает задачи, есть всегда (JDK 25), а отдельный файл — проще
 * для проверки и одинаков на любой Windows. Запуск «java Fetch.java» компилирует его в памяти —
 * в каталоге ничего не появляется.
 */

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.time.Duration;
import java.util.HexFormat;
import java.util.Locale;

public class Fetch {

    public static void main(String[] args) throws NoSuchAlgorithmException {
        if (args.length != 2) {
            System.err.println("usage: java Fetch.java <jar url> <jar path>");
            System.exit(1);
        }
        String url = args[0];
        Path jar = Path.of(args[1]).toAbsolutePath();
        Path part = jar.resolveSibling(jar.getFileName() + ".part");
        HttpClient http = HttpClient.newBuilder()
                .followRedirects(HttpClient.Redirect.NORMAL)        // релиз GitHub отдаёт адрес хранилища
                .connectTimeout(Duration.ofSeconds(30))
                .build();

        try {
            Files.createDirectories(jar.getParent());
            HttpResponse<Path> answer = http.send(request(url), HttpResponse.BodyHandlers.ofFile(part));
            if (answer.statusCode() != 200) {
                throw new IOException("HTTP " + answer.statusCode());
            }
        } catch (IOException | InterruptedException e) {
            quietlyDelete(part);
            System.exit(2);
        }

        String sums = null;
        try {
            HttpResponse<String> answer = http.send(request(url + ".sha256"), HttpResponse.BodyHandlers.ofString());
            if (answer.statusCode() != 200) {
                throw new IOException("HTTP " + answer.statusCode());
            }
            sums = answer.body();
        } catch (IOException | InterruptedException e) {
            quietlyDelete(part);
            System.exit(4);
        }

        String want = sums.strip().split("\\s+")[0].toLowerCase(Locale.ROOT);
        String got;
        try {
            got = HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(Files.readAllBytes(part)));
        } catch (IOException e) {
            quietlyDelete(part);
            System.exit(2);
            return;
        }
        if (!want.matches("[0-9a-f]{64}") || !got.equals(want)) {
            quietlyDelete(part);
            System.err.println("  want: " + want);
            System.err.println("  got:  " + got);
            System.exit(3);
        }

        try {
            Files.move(part, jar, StandardCopyOption.REPLACE_EXISTING);
        } catch (IOException e) {
            quietlyDelete(part);
            System.exit(2);
        }
    }

    private static HttpRequest request(String url) {
        return HttpRequest.newBuilder(URI.create(url))
                .timeout(Duration.ofMinutes(2))
                .header("User-Agent", "hammerhall-fetch")
                .GET()
                .build();
    }

    private static void quietlyDelete(Path file) {
        try {
            Files.deleteIfExists(file);
        } catch (IOException ignored) {
            // не удалился — останется мусор с временным именем; следующая загрузка его перезапишет
        }
    }
}
