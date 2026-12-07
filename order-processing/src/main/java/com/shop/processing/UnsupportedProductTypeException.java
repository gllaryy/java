package com.shop.processing;

public class UnsupportedProductTypeException extends RuntimeException {
    public UnsupportedProductTypeException(Class<?> expected, Class<?> actual) {
        super("Очікувався тип " + expected.getSimpleName()
                + ", отримано " + actual.getSimpleName());
    }
}