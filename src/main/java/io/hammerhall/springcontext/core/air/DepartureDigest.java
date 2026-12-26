package io.hammerhall.springcontext.core.air;

/**
 * Сводка вылетов: одна строка о том, что на табло.
 */
public final class DepartureDigest {

    private final FlapBoard board;

    /** @param board табло, по которому составляют сводку */
    public DepartureDigest(FlapBoard board) {
        this.board = board;
    }

    /** Сводка на эту минуту: {@code вылетают: SU1402, SU34}. */
    public String text() {
        return "вылетают: " + String.join(", ", board.departures());
    }
}
