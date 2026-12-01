package com.shop.orders;

import com.shop.model.Product;

/**
 * Замовлення на товар типу {@code T}. Тип обмежений {@link Product}.
 */
public record Order<T extends Product>(T product, int quantity) {

    public double total() {
        return product.getPrice() * quantity;
    }
}
