package com.shop.app;

import com.shop.model.Clothing;
import com.shop.model.Electronics;
import com.shop.model.Order;
import com.shop.model.Product;
import com.shop.model.ProductFactory;
import com.shop.processing.OrderProcessor;
import com.shop.storage.OrderRepository;
import com.shop.threads.OrderExecutor;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.IntStream;

public class Main {
    public static void main(String[] args) throws Exception {
        var repo = new OrderRepository<Electronics>();
        var processor = new OrderProcessor<>(Electronics.class);
        var executor = new OrderExecutor<>(processor, repo);

        List<Order<Electronics>> orders = IntStream.rangeClosed(1, 10)
                .mapToObj(i -> new Order<>(i, ProductFactory.randomElectronics(), i % 4))
                .toList();

        executor.submitAll(orders);
        executor.shutdown();

        System.out.println("Збережено замовлень: " + repo.findAll().size());

        List<Order<? extends Product>> mixed = new ArrayList<>(orders);
        mixed.add(new Order<>(100, ProductFactory.randomClothing(), 2));

        System.out.println("Замовлення одягу:");
        OrderProcessor.filterByType(mixed, Clothing.class)
                .forEach(System.out::println);
    }
}