package com.shop.model;

import com.github.javafaker.Faker;

import java.math.BigDecimal;

public final class ProductFactory {
    private static final Faker FAKER = new Faker();

    private ProductFactory() {
    }

    public static Electronics randomElectronics() {
        return Electronics.builder()
                .name(FAKER.commerce().productName())
                .price(BigDecimal.valueOf(FAKER.number().randomDouble(2, 50, 2000)))
                .brand(FAKER.company().name())
                .warrantyMonths(FAKER.number().numberBetween(6, 36))
                .build();
    }

    public static Clothing randomClothing() {
        return Clothing.builder()
                .name(FAKER.commerce().productName())
                .price(BigDecimal.valueOf(FAKER.number().randomDouble(2, 10, 300)))
                .size(FAKER.options().option("S", "M", "L", "XL"))
                .material(FAKER.commerce().material())
                .build();
    }
}