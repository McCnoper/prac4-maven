package org.example.service;

public class OrderServiceBad {
    // Залежність створюється жорстко всередині сервісу
    private final SequentialNumberGenerator generator = new SequentialNumberGenerator();

    public void createOrder(String item) {
        String number = generator.nextNumber();
        System.out.println("[OrderServiceBad] Створено замовлення #" + number + ": " + item);
    }
}