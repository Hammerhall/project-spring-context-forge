package io.hammerhall.springcontext.core.sto;

/**
 * Деньги: рубли и копейки.
 *
 * @param rubles  целые рубли
 * @param kopecks копейки, от 0 до 99
 */
public record Money(long rubles, int kopecks) implements Comparable<Money> {

    public Money {
        if (rubles < 0 || kopecks < 0 || kopecks > 99) {
            throw new IllegalArgumentException("Таких денег не бывает: " + rubles + " руб. " + kopecks + " коп.");
        }
    }

    @Override
    public int compareTo(Money other) {
        return rubles == other.rubles ? Integer.compare(kopecks, other.kopecks) : Long.compare(rubles, other.rubles);
    }
}
