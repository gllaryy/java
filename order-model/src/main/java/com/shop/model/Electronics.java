package com.shop.model;

import lombok.Getter;
import lombok.ToString;
import lombok.experimental.SuperBuilder;

@Getter
@ToString(callSuper = true)
@SuperBuilder
public class Electronics extends Product {
    private final String brand;
    private final int warrantyMonths;
}