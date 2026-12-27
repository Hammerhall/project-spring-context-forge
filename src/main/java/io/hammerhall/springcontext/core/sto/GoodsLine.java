package io.hammerhall.springcontext.core.sto;

/**
 * Строка товара в тетради поставщика — так, как её написали: чего не вписали, то {@code null}.
 *
 * @param name      название
 * @param boxes     сколько коробок
 * @param price     цена, рубли
 * @param salePrice цена со скидкой, рубли; скидки может и не быть
 */
public record GoodsLine(String name, int boxes, Integer price, Integer salePrice) {
}
