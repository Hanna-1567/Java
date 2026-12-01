package com.shop.orders;

import com.shop.model.Product;
import com.shop.orders.internal.OrderValidator;
import com.shop.storage.OrderRepository;

/**
 * Обробник замовлень для товарів типу {@code T}. Обмеження {@code T extends Product}
 * не дає створити обробник для типу, який не є товаром (наприклад, {@code OrderProcessor<String>}).
 */
public class OrderProcessor<T extends Product> {
    private final Class<T> type;
    private final OrderRepository<? super T> repository;

    public OrderProcessor(Class<T> type, OrderRepository<? super T> repository) {
        this.type = type;
        this.repository = repository;
    }

    public void process(Order<? extends T> order) {
        OrderValidator.validate(order);

        // Через стирання типів у рантаймі T невідомий, тому тип товару перевіряємо явно через Class<T>.
        Product product = order.product();
        if (!type.isInstance(product)) {
            throw new OrderProcessingException(
                    "Expected " + type.getSimpleName() + " but got " + product.getClass().getSimpleName(), order);
        }

        repository.save(type.cast(product));
        System.out.printf("[%s] Processing order for: %s x%d = %.2f%n",
                Thread.currentThread().getName(), product.getName(), order.quantity(), order.total());
    }
}
