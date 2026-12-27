package io.hammerhall.springcontext.core.sto;

import java.util.ArrayList;
import java.util.List;

/** Тележка покупателя. */
public class ShopCart {

    private final List<Goods> goods = new ArrayList<>();
    private boolean closed;

    /** Положить товар. */
    public synchronized void put(Goods item) {
        if (closed) {
            throw new IllegalStateException("Тележку уже сдали, товар в неё не положить: " + item.name());
        }
        goods.add(item);
    }

    /** Заплатили за всё: тележка пуста, а в ответе — что купили. */
    public synchronized List<String> paid() {
        List<String> bought = names();
        goods.clear();
        return bought;
    }

    /** Что в ней лежит, по порядку. */
    public synchronized List<String> names() {
        return goods.stream().map(Goods::name).toList();
    }

    /** Сдать тележку: товар, который в ней остался, возвращается на полки. */
    public synchronized void close() {
        if (!closed) {
            closed = true;
            goods.forEach(Goods::backToShelf);
        }
    }
}
