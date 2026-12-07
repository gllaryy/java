package com.shop.processing;

import com.shop.model.Order;
import com.shop.model.Product;
import com.shop.processing.internal.OrderValidator;

import java.util.List;

public class OrderProcessor<T extends Product> {
    private final Class<T> type;
    public OrderProcessor(Class<T> type) {
        this.type = type;
    }

    public void process(Order<T> order) throws InvalidOrderException {
        if (!OrderValidator.isQuantityValid(order)) {
            throw new InvalidOrderException(
                    "Кількість має бути > 0, замовлення #" + order.id());
        }
        if (!type.isInstance(order.product())) {
            throw new UnsupportedProductTypeException(type, order.product().getClass());
        }
        System.out.printf("[%s] Замовлення #%d: %s x%d%n",
                Thread.currentThread().getName(),
                order.id(),
                order.product().getName(),
                order.quantity());
    }

    @SuppressWarnings("unchecked")
    public static <P extends Product> List<Order<P>> filterByType(
            List<? extends Order<? extends Product>> orders, Class<P> type) {
        return orders.stream()
                .filter(o -> type.isInstance(o.product()))   // лямбда
                .map(o -> (Order<P>) o)
                .toList();
    }
}