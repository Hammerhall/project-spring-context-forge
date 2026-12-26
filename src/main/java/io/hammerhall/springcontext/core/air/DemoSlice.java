package io.hammerhall.springcontext.core.air;

/**
 * Срез демобазы — строки, из которых {@link DemoData} собирает справочник, флот и схемы салонов.
 *
 * <p>Данные — демобаза «Авиаперевозки» Postgres Professional (github.com/postgrespro/demodb), лицензия MIT:
 * текст и уведомление — {@code demodb/LICENSE-demodb.txt} и {@code demodb/SOURCE.md} в ресурсах этого пакета.
 * Значения не правлены. Класс порождён {@code dev/demodb/srez.py} — руками не правится.
 */
final class DemoSlice {

    private DemoSlice() {
    }

    /** Код | название | город | код страны | страна | долгота | широта | часовой пояс. */
    static final String AIRPORTS = """
            SVO | Шереметьево | Москва | RU | Россия | 37.4146 | 55.9726 | Europe/Moscow
            VKO | Внуково | Москва | RU | Россия | 37.2615 | 55.5915 | Europe/Moscow
            DME | Домодедово | Москва | RU | Россия | 37.9063 | 55.4088 | Europe/Moscow
            LED | Пулково | Санкт-Петербург | RU | Россия | 30.2625 | 59.8003 | Europe/Moscow
            KZN | Казань | Казань | RU | Россия | 49.2787 | 55.6062 | Europe/Moscow
            AER | Сочи | Сочи | RU | Россия | 39.9566 | 43.4499 | Europe/Moscow
            SVX | Кольцово | Екатеринбург | RU | Россия | 60.8027 | 56.7431 | Asia/Yekaterinburg
            OVB | Толмачёво | Новосибирск | RU | Россия | 82.6507 | 55.0126 | Asia/Novosibirsk
            KJA | Емельяново | Красноярск | RU | Россия | 92.4933 | 56.1729 | Asia/Krasnoyarsk
            DEL | Индира Ганди | Дели | IN | Индия | 77.1031 | 28.5665 | Asia/Kolkata
            KTM | Трибхуван | Катманду | NP | Непал | 85.3591 | 27.6966 | Asia/Kathmandu
            PEK | Шоуду | Пекин | CN | Китай | 116.585 | 40.0801 | Asia/Shanghai
            HND | Ханеда | Токио | JP | Япония | 139.78 | 35.5523 | Asia/Tokyo
            JFK | Джон Кеннеди | Нью-Йорк | US | Соединенные Штаты | -73.7789 | 40.6398 | America/New_York
            AKL | Окленд | Окленд | NZ | Новая Зеландия | 174.792 | -37.0081 | Pacific/Auckland
            """;

    /** Код | модель | дальность, км | скорость, км/ч | в работе ли (t, f). */
    static final String AIRPLANES = """
            32N | Аэробус A320neo | 6500 | 830 | t
            339 | Аэробус A330-900neo | 13300 | 870 | t
            351 | Аэробус A350-1000 | 16700 | 913 | t
            35X | Аэробус A350F | 8700 | 903 | f
            76F | Боинг 767-300F | 6000 | 850 | f
            77W | Боинг 777-300ER | 14600 | 905 | t
            789 | Боинг 787-9 Dreamliner | 14000 | 913 | t
            7M7 | Боинг 737 MAX 7 | 7000 | 840 | t
            CR7 | Бомбардье CRJ700 | 3100 | 829 | t
            E70 | Эмбраэр E170 | 4000 | 800 | t
            """;

    /** Код модели | отрезки рядов по порядку: ряды, буквы мест, класс обслуживания. У грузовых мест нет. */
    static final String SEATS = """
            32N | 1-7 ACDF Business; 10-30 ABCDEF Economy; 8-9 ABCDEF Economy
            339 | 1-7 ACGJ Business; 8 A Business; 20-23 ABCDGHJ Comfort; 30-54 ABCDFGHJ Economy; 55-57 ABCDGHJ Economy; 58 CDG Economy
            351 | 11 AEFK Business; 12 BDGJ Business; 1 AEFK Business; 2 BDGJ Business; 3 AEFK Business; 4 BDGJ Business; 5 AEFK Business; 6 BDGJ Business; 7 AEFK Business; 8 BDGJ Business; 9 AEFK Business; 16 ABDEFJK Economy; 17-29 ABCDEFHJK Economy; 30 ACHK Economy; 31 ABCHJK Economy; 32-47 ABCDEFHJK Economy; 48 DEF Economy
            77W | 1-5 ACDGHK Business; 11-16 ACDEFGHK Comfort; 17-36 ABCDEFGHJK Economy; 37 DEFG Economy; 38 ABCHJK Economy; 39-46 ABCDEFGHJK Economy; 47-50 ACDEFGHK Economy; 51 DEFG Economy
            789 | 10-12 ADFL Business; 1-9 ADFL Business; 20-22 ACDEFJL Comfort; 30-35 ABCDEFJKL Economy; 42-43 ABCJKL Economy; 44-55 ABCDEFJKL Economy; 56-57 BCDEFJK Economy
            7M7 | 1-4 ABEF Business; 10-29 ABCDEF Economy; 6-9 ABCDEF Economy
            CR7 | 1-2 ACD Business; 7-9 ABCD Comfort; 10-22 ABCD Economy
            E70 | 1-2 ACD Business; 10-24 ABCD Economy; 7-9 ABCD Economy
            """;
}
