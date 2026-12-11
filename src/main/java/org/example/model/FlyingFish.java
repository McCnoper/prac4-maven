package org.example.model;

public class FlyingFish implements Movable, Feedable {
    private final String name;

    public FlyingFish(String name) {
        this.name = name;
    }

    @Override
    public void move(int distance) {
        System.out.println(name + " пролітає/пропливає " + distance + " м.");
    }

    @Override
    public void feed(String food) {
        System.out.println(name + " поїдає корм: " + food);
    }

    // Розв'язання конфлікту default-методів status() з двох інтерфейсів
    @Override
    public String status() {
        return Movable.super.status() + " | " + Feedable.super.status();
    }
}