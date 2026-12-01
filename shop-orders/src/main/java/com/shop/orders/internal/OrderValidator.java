package com.shop.orders.internal;

import com.shop.orders.Order;
import com.shop.orders.OrderProcessingException;

/**
 * Внутрішній клас модуля shop.orders.
 * Клас public, щоб його бачив OrderProcessor з іншого пакета цього ж модуля,
 * але пакет internal НЕ експортується в module-info.java, тому інші модулі доступу до нього не мають.
 */
public final class OrderValidator {

    private OrderValidator() {
    }

    public static void validate(Order<?> order) {
        if (order == null) {
            throw new OrderProcessingException("Order is null", null);
        }
        if (order.product() == null) {
            throw new OrderProcessingException("Order has no product", order);
        }
        if (order.quantity() <= 0) {
            throw new OrderProcessingException("Quantity must be positive: " + order.quantity(), order);
        }
        if (order.product().getPrice() <= 0) {
            throw new OrderProcessingException("Price must be positive: " + order.product().getPrice(), order);
        }
    }
}
