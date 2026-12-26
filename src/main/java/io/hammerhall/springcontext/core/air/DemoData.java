package io.hammerhall.springcontext.core.air;

import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;

/**
 * Срез демобазы Postgres Pro: справочник, флот и схемы салонов.
 *
 * <p>15 аэропортов, 10 моделей, 1741 место; откуда они и что с ними сделано — {@code demodb/SOURCE.md}
 * в ресурсах этого пакета.
 *
 * <p>Каждый вызов {@link #airports()}, {@link #fleet()}, {@link #seatMaps()} — <b>новый</b>
 * объект с теми же данными.
 */
public final class DemoData {

    private DemoData() {
    }

    /** Новый справочник: 15 аэропортов среза, в порядке среза — от Шереметьева до Окленда. */
    public static AirportDirectory airports() {
        return new ListDirectory(Slice.AIRPORTS);
    }

    /** Справочник из своих аэропортов — в том порядке, в каком переданы. */
    public static AirportDirectory airportsOf(List<Airport> airports) {
        return new ListDirectory(List.copyOf(airports));
    }

    /** Новый флот: 10 моделей демобазы, две из них — грузовые, не в работе. */
    public static Fleet fleet() {
        return new ListFleet(Slice.AIRPLANES);
    }

    /** Флот из своих моделей — в том порядке, в каком переданы. */
    public static Fleet fleetOf(List<Airplane> airplanes) {
        return new ListFleet(List.copyOf(airplanes));
    }

    /** Новые схемы салонов всего флота. */
    public static SeatMaps seatMaps() {
        return new MapSeatMaps(Slice.SEAT_MAPS);
    }

    private record ListDirectory(List<Airport> airports) implements AirportDirectory {
    }

    private record ListFleet(List<Airplane> airplanes) implements Fleet {
    }

    private record MapSeatMaps(Map<String, SeatMap> maps) implements SeatMaps {

        @Override
        public SeatMap of(String airplaneCode) {
            SeatMap map = maps.get(airplaneCode);
            if (map == null) {
                throw new IllegalArgumentException("во флоте нет модели " + airplaneCode);
            }
            return map;
        }
    }

    /** Данные среза — разбираются один раз, при первом обращении. */
    private static final class Slice {
        static final List<Airport> AIRPORTS = rows(DemoSlice.AIRPORTS).map(f -> new Airport(
                f[0], f[1], f[2], f[3], f[4],
                Double.parseDouble(f[5]), Double.parseDouble(f[6]), ZoneId.of(f[7]))).toList();
        static final List<Airplane> AIRPLANES = rows(DemoSlice.AIRPLANES).map(f -> new Airplane(
                f[0], f[1], Integer.parseInt(f[2]), Integer.parseInt(f[3]), f[4].equals("t"))).toList();
        static final Map<String, SeatMap> SEAT_MAPS = seatMaps();

        private static Map<String, SeatMap> seatMaps() {
            Map<String, SeatMap> maps = new LinkedHashMap<>();
            AIRPLANES.forEach(airplane -> maps.put(airplane.code(), new SeatMap(airplane.code(), List.of())));
            rows(DemoSlice.SEATS).forEach(f -> maps.put(f[0], new SeatMap(f[0], seats(f[1]))));
            return Collections.unmodifiableMap(maps);
        }

        /** Отрезки рядов — в места: {@code 1-7 ACDF Business} — с {@code 1A} по {@code 7F}. */
        private static List<Seat> seats(String segments) {
            List<Seat> seats = new ArrayList<>();
            for (String segment : segments.split("; ")) {
                String[] part = segment.split(" ");
                String[] rows = part[0].split("-");
                Fare fare = Fare.of(part[2]);
                for (int row = Integer.parseInt(rows[0]); row <= Integer.parseInt(rows[rows.length - 1]); row++) {
                    for (char letter : part[1].toCharArray()) {
                        seats.add(new Seat(row + String.valueOf(letter), fare));
                    }
                }
            }
            return seats;
        }

        private static Stream<String[]> rows(String text) {
            return text.lines().map(line -> line.split(" \\| "));
        }
    }
}
