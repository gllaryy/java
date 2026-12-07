package com.shop.model;

import lombok.Getter;
import lombok.ToString;
import lombok.experimental.SuperBuilder;

import java.math.BigDecimal;

@Getter
@ToString
@SuperBuilder
public abstract class Product {
    private final String name;
    private final BigDecimal price;
}