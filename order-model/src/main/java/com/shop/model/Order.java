package com.shop.model;

public record Order<T extends Product>(long id, T product, int quantity) {
}