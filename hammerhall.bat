@echo off
REM ============================================================
REM  Hammerhall CLI — обёртка-загрузчик для Windows.
REM  Логика та же, что в hammerhall: скачать при первом запуске,
REM  сверить сумму, дальше просто запускать.
REM
REM  ── Как приезжает обновление ────────────────────────────────
REM  Версия закреплена ЗДЕСЬ и входит в имя файла. Подняли версию —
REM  обёртка не находит jar и качает новый, то есть обновление
REM  доезжает вместе с `git pull` кузницы.
REM
REM  НИКОГДА не перевыкладывайте один номер версии с другим
REM  содержимым: имя файла то же, обёртка считает клиент скачанным,
REM  и человек навсегда остаётся со старым.
REM
REM  ── Сумма — до первого запуска (с 0.2.0) ────────────────────
REM  Рядом с jar в релизе лежит cli-<версия>.jar.sha256 — одна строка
REM  формата sha256sum. Скачивает и сверяет .hammerhall\Fetch.java —
REM  маленькая программа на Java рядом с клиентом (с 10.12.2026): jar
REM  во временный файл, сумма, сверка, и только тогда настоящее имя;
REM  не сошлось — файл удаляется, клиент не запускается. Коды выхода:
REM  2 — не скачался jar, 4 — не скачалась сумма, 3 — сумма не сошлась.
REM  Java здесь и так нужна — без неё не решить ни одной задачи.
REM
REM  `hammerhall update` — принудительно перекачать. Перехватывается
REM  ДО запуска java: на Windows работающий jar заблокирован, и сам
REM  себя клиент заменить не может.
REM
REM  ⚠️ EnableDelayedExpansion обязателен. Раньше URL собирался внутри
REM  блока if (...) через %URL%, а cmd подставляет переменные при
REM  разборе ВСЕГО блока — то есть до того, как set выполнится.
REM  В загрузку уезжал пустой адрес, и она молча не работала.
REM  Внутри блоков переменные читаются только как !URL!.
REM
REM  ── Кодировка консоли ───────────────────────────────────────
REM  chcp 65001 переводит консоль в UTF-8 — с 0.2.0 сразу, первой
REM  командой: этот файл записан в UTF-8, и до переключения cmd читал
REM  русские строки самой обёртки («Загружаю клиент…») в cp866 —
REM  выходила каша. Клиент и без этого читаем: привязанный к консоли,
REM  он кодирует вывод её страницей сам; но в cp866 нет ни длинного
REM  тире, ни значков ✓ ⚠ ✗.
REM
REM  Страница меняется только в этом окне и только на время команды:
REM  прежняя запоминается и возвращается на любом выходе — все пути
REM  ведут в :end.
REM ============================================================
setlocal EnableDelayedExpansion

REM Номер страницы — из второго поля вывода chcp: текст вокруг переведён,
REM число — нет.
set PAGE=
for /f "tokens=2 delims=:" %%p in ('chcp') do set PAGE=%%p
set PAGE=%PAGE: =%
chcp 65001 >nul

set VERSION=0.3.0
set REPO=Hammerhall/hammerhall-cli

set ROOT=%~dp0
set DIR=%ROOT%.hammerhall
set JAR=%DIR%\cli-%VERSION%.jar
set URL=https://github.com/%REPO%/releases/download/v%VERSION%/cli-%VERSION%.jar
set CODE=0

where java >nul 2>nul
if errorlevel 1 (
    echo Нужна Java. Она же нужна, чтобы решать задачи — поставьте JDK 25.
    set CODE=1
    goto :end
)

if /i "%~1"=="update" (
    if exist "%DIR%" del /q "%DIR%\cli-*.jar" 2>nul
    if exist "%DIR%" del /q "%DIR%\*.part" 2>nul
    call :download
    if errorlevel 1 (
        set CODE=1
        goto :end
    )
    echo Клиент обновлён до %VERSION%.
    goto :end
)

if not exist "%JAR%" (
    call :download
    if errorlevel 1 (
        set CODE=1
        goto :end
    )
)

java -jar "%JAR%" %*
set CODE=%errorlevel%

:end
if not "%PAGE%"=="" chcp %PAGE% >nul
exit /b %CODE%

:download
echo Загружаю клиент %VERSION%...
if not exist "%DIR%" mkdir "%DIR%"
REM Во временный файл, потом переименование: оборвётся связь на середине —
REM останется мусор с временным именем, а не битый jar под правильным.
REM Имя jar получает только после сверки суммы. Всё это — Fetch.java.
if not exist "%DIR%\Fetch.java" (
    echo Нет файла .hammerhall\Fetch.java — он приезжает вместе с кузницей.
    echo Обновите кузницу: git pull. Файл пропал из папки — git checkout -- .hammerhall/Fetch.java
    exit /b 1
)
java -Djava.net.useSystemProxies=true "%DIR%\Fetch.java" "%URL%" "%JAR%"
set DL=%errorlevel%
if "%DL%"=="0" goto :downloaded
if "%DL%"=="1" (
    echo Java не смогла запустить .hammerhall\Fetch.java — нужна JDK 25: проверьте java -version.
    exit /b 1
)
if "%DL%"=="3" (
    echo Скачанный клиент не совпал с опубликованной суммой — файл удалён, запускать не буду.
    echo Повторите позже. Не проходит — напишите нам: это может быть подмена по дороге.
    exit /b 1
)
if "%DL%"=="4" (
    echo Не удалось скачать сумму клиента — проверьте связь: %URL%.sha256
    exit /b 1
)
echo Не удалось скачать клиент — проверьте связь: %URL%
exit /b 1

:downloaded
REM Прошлые версии больше не нужны: обёртка запускает только свою.
for %%f in ("%DIR%\cli-*.jar") do (
    if /i not "%%~nxf"=="cli-%VERSION%.jar" del /q "%%f" >nul 2>nul
)
exit /b 0
