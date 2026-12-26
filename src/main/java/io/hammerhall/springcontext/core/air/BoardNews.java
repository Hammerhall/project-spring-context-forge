package io.hammerhall.springcontext.core.air;

/**
 * Новость о борте. Видов новостей много, и со временем их становится больше; общее у всех одно — номер борта и слова,
 * которыми о случившемся говорят.
 */
public interface BoardNews {

    /** Бортовой номер: {@code RA-73501}. */
    String board();

    /** Что случилось: «вылетел». */
    String text();

    /** Борт заправили. */
    record Refuelled(String board, int liters) implements BoardNews {
        @Override
        public String text() {
            return "заправлен: " + liters + " л";
        }
    }

    /** Загрузили багаж. */
    record Loaded(String board, int bags) implements BoardNews {
        @Override
        public String text() {
            return "багаж загружен: " + bags;
        }
    }

    /** Закончили посадку. */
    record Boarded(String board, int passengers) implements BoardNews {
        @Override
        public String text() {
            return "посадка окончена: " + passengers;
        }
    }

    /** Борт в воздухе. */
    record Departed(String board) implements BoardNews {
        @Override
        public String text() {
            return "вылетел";
        }
    }
}
