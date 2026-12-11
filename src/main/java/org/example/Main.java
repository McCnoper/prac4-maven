package org.example;

import org.example.model.*;
import org.example.service.*;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Дослід 1: Абстрактний клас Animal та нащадки Bird, Fish ===");
        // Помилка компіляції при спробі створити екземпляр напряму:
        // Animal a = new Animal("Тест"); // Animal is abstract; cannot be instantiated

        Animal bird = new Bird("Синиця");
        Animal fish = new Fish("Карась");

        System.out.println(bird.sleep());
        System.out.println(bird.makeSound());
        System.out.println(fish.sleep());
        System.out.println(fish.makeSound());

        System.out.println("\n=== Дослід 2: Інтерфейси Movable, Feedable та default-методи ===");
        FlyingFish flyingFish = new FlyingFish("Летюча риба");

        Movable movableRef = flyingFish;
        movableRef.move(15);
        // movableRef.feed("планктон"); // Помилка компіляції: метод feed() недоступний через Movable

        Feedable feedableRef = flyingFish;
        feedableRef.feed("криль");
        // feedableRef.move(10); // Помилка компіляції: метод move() недоступний через Feedable

        System.out.println("Статус після розв'язання конфлікту: " + flyingFish.status());

        System.out.println("\n=== Дослід 3: Залежність сервісу та передача через конструктор ===");
        OrderServiceBad badService = new OrderServiceBad();
        badService.createOrder("Кабель USB-C");
        badService.createOrder("Клавіатура");

        // Підстановка різних реалізацій без зміни коду OrderService
        OrderService seqOrderService = new OrderService(new SequentialNumberGenerator());
        seqOrderService.createOrder("Миша");
        seqOrderService.createOrder("Килимок");

        OrderService prefixOrderService = new OrderService(new PrefixNumberGenerator("ORD"));
        prefixOrderService.createOrder("Монітор");
        prefixOrderService.createOrder("Навушники");
    }
}