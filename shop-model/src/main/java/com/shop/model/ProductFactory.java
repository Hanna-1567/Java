package com.shop.model;

import com.github.javafaker.Faker;

/**
 * Створює товари через Lombok-білдери та наповнює їх випадковими даними з JavaFaker.
 */
public class ProductFactory {
    private final Faker faker = new Faker();

    public Electronics createElectronics() {
        return Electronics.builder()
                .id(faker.bothify("EL-####"))
                .name(faker.commerce().productName())
                .price(faker.number().randomDouble(2, 100, 50_000))
                .brand(faker.company().name())
                .warrantyMonths(faker.number().numberBetween(6, 37))
                .build();
    }

    public Clothing createClothing() {
        return Clothing.builder()
                .id(faker.bothify("CL-####"))
                .name(faker.commerce().productName())
                .price(faker.number().randomDouble(2, 100, 5_000))
                .size(faker.options().option("XS", "S", "M", "L", "XL"))
                .color(faker.color().name())
                .material(faker.commerce().material())
                .build();
    }
}
