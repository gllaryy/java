package com.shop.threads;

import com.shop.model.Order;
import com.shop.model.Product;
import com.shop.processing.InvalidOrderException;
import com.shop.processing.OrderProcessor;
import com.shop.storage.OrderRepository;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class OrderExecutor<T extends Product> {
    private final OrderProcessor<T> processor;
    private final OrderRepository<T> repository;
    private final ExecutorService pool = Executors.newFixedThreadPool(4);

    public OrderExecutor(OrderProcessor<T> processor, OrderRepository<T> repository) {
        this.processor = processor;
        this.repository = repository;
    }

    public void submitAll(List<Order<T>> orders) {
        orders.forEach(this::submit);
    }

    private void submit(Order<T> order) {
        pool.execute(() -> {
            try {
                processor.process(order);
                repository.save(order);
            } catch (InvalidOrderException e) {
                System.err.println("[" + Thread.currentThread().getName()
                        + "] Помилка: " + e.getMessage());
            }
        });
    }

    public void shutdown() throws InterruptedException {
        pool.shutdown();
        pool.awaitTermination(10, TimeUnit.SECONDS);
    }
}