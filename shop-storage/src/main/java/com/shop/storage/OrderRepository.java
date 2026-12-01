package com.shop.storage;

import com.shop.model.Product;

import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Потокобезпечне сховище оброблених замовлень.
 * Тип {@code T} обмежений {@link Product}, тому зберігати можна лише товари або їхні підтипи.
 */
public class OrderRepository<T extends Product> {
    private final Map<String, T> storage = new ConcurrentHashMap<>();

    public void save(T product) {
        Objects.requireNonNull(product, "product must not be null");
        storage.put(product.getId(), product);
    }

    /**
     * Фільтрація за типом: повертає лише елементи підтипу {@code S} (наприклад, лише Electronics).
     */
    public <S extends T> List<S> findByType(Class<S> type) {
        return storage.values().stream()
                .filter(type::isInstance)
                .map(type::cast)
                .toList();
    }

    public int size() {
        return storage.size();
    }
}
