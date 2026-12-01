package com.shop.app;

import com.shop.concurrency.OrderExecutor;
import com.shop.model.Clothing;
import com.shop.model.Electronics;
import com.shop.model.Product;
import com.shop.model.ProductFactory;
import com.shop.orders.Order;
import com.shop.orders.OrderProcessingException;
import com.shop.orders.OrderProcessor;
import com.shop.storage.OrderRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import java.util.stream.Stream;

public class Main {

    public static void main(String[] args) {
        ProductFactory factory = new ProductFactory();

        // Посилання на методи: генеруємо товари через фабрику (Lombok @Builder + JavaFaker)
        List<Product> products = new ArrayList<>();
        Stream.generate(factory::createElectronics).limit(4).forEach(products::add);
        Stream.generate(factory::createClothing).limit(4).forEach(products::add);

        // Лямбди: фільтруємо товари за типом і створюємо замовлення
        List<Order<Electronics>> electronicsOrders = new ArrayList<>(products.stream()
                .filter(p -> p instanceof Electronics)
                .map(Electronics.class::cast)
                .map(p -> new Order<>(p, ThreadLocalRandom.current().nextInt(1, 4)))
                .toList());
        List<Order<Clothing>> clothingOrders = products.stream()
                .filter(p -> p instanceof Clothing)
                .map(Clothing.class::cast)
                .map(p -> new Order<>(p, ThreadLocalRandom.current().nextInt(1, 6)))
                .toList();

        // Невалідне замовлення: буде відхилене валідатором у потоці
        electronicsOrders.add(new Order<>(factory.createElectronics(), 0));

        OrderRepository<Product> repository = new OrderRepository<>();
        OrderProcessor<Electronics> electronicsProcessor = new OrderProcessor<>(Electronics.class, repository);
        OrderProcessor<Clothing> clothingProcessor = new OrderProcessor<>(Clothing.class, repository);

        System.out.println("=== Багатопотокова обробка замовлень ===");
        try (OrderExecutor executor = new OrderExecutor(3)) {
            executor.processAll(electronicsProcessor, electronicsOrders);
            executor.processAll(clothingProcessor, clothingOrders);
        }

        System.out.println("\n=== Обробка виключення з узагальненими типами ===");
        demoWrongType(electronicsProcessor, factory);

        System.out.println("\n=== Сховище: всього " + repository.size() + " ===");
        System.out.println("Electronics:");
        repository.findByType(Electronics.class).forEach(System.out::println);
        System.out.println("Clothing:");
        repository.findByType(Clothing.class).forEach(System.out::println);
    }

     //Через raw-тип компілятор пропускає замовлення на одяг в обробник електроніки
     //(лише unchecked-попередження). Обробник ловить це у рантаймі та кидає OrderProcessingException.

    @SuppressWarnings({"unchecked", "rawtypes"})
    private static void demoWrongType(OrderProcessor<Electronics> processor, ProductFactory factory) {
        Order rawOrder = new Order<>(factory.createClothing(), 1);
        try {
            processor.process(rawOrder);
        } catch (OrderProcessingException e) {
            System.out.println("[error] " + e.getMessage() + " -> " + e.getOrder().product().getName());
        }
    }
}
