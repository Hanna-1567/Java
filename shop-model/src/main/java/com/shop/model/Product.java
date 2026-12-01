package com.shop.model;

import lombok.AllArgsConstructor;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.ToString;

/**
 * Базовий тип товару. Узагальнення в інших модулях обмежені саме ним: {@code <T extends Product>}.
 */
@Getter
@ToString
@AllArgsConstructor(access = AccessLevel.PROTECTED)
public abstract class Product {
    private final String id;
    private final String name;
    private final double price;
}
