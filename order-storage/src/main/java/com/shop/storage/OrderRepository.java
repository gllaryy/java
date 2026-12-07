package com.shop.storage;

import com.shop.model.Order;
import com.shop.model.Product;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

public class OrderRepository<T extends Product> {
    private final Map<Long, Order<T>> store = new ConcurrentHashMap<>();

    public void save(Order<T> order) {
        store.put(order.id(), order);
    }

    public Optional<Order<T>> findById(long id) {
        return Optional.ofNullable(store.get(id));
    }

    public Collection<Order<T>> findAll() {
        return List.copyOf(store.values());
    }
}