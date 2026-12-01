package com.shop.concurrency;

import com.shop.model.Product;
import com.shop.orders.Order;
import com.shop.orders.OrderProcessor;

import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

//Управління потоками: кожне замовлення обробляється окремою задачею в пулі потоків.

public class OrderExecutor implements AutoCloseable {
    private final ExecutorService executor;

    public OrderExecutor(int threads) {
        this.executor = Executors.newFixedThreadPool(threads,
                Thread.ofPlatform().name("order-worker-", 1).factory());
    }

    public <T extends Product> void processAll(OrderProcessor<T> processor, List<? extends Order<? extends T>> orders) {
        // Лямбда створює задачу для потоку
        List<Future<?>> futures = orders.stream()
                .<Future<?>>map(order -> executor.submit(() -> processor.process(order)))
                .toList();

        // Посилання на метод: чекаємо завершення кожної задачі
        futures.forEach(this::await);
    }

    private void await(Future<?> future) {
        try {
            future.get();
        } catch (ExecutionException e) {
            // Виняток з потоку (наприклад, OrderProcessingException) приходить загорнутим в ExecutionException
            System.out.printf("[error] %s%n", e.getCause().getMessage());
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    @Override
    public void close() {
        executor.close();
    }
}
