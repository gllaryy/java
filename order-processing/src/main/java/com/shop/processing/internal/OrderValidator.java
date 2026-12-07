package com.shop.processing.internal;

import com.shop.model.Order;
import com.shop.model.Product;

public final class OrderValidator {
    private OrderValidator() {
    }

    public static boolean isQuantityValid(Order<? extends Product> order) {
        return order.quantity() > 0;
    }
}