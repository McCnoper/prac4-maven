package org.example.service;

public class OrderService {
    private final NumberGenerator generator;

    public OrderService(NumberGenerator generator) {
        this.generator = generator;
    }

    public void createOrder(String item) {
        String number = generator.nextNumber();
        System.out.println("[OrderService] Створено замовлення #" + number + ": " + item);
    }
}