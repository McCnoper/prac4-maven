package org.example.model;

public abstract class Animal {
    protected String name;

    public Animal(String name) {
        this.name = name;
    }

    // Звичайний (конкретний) метод
    public String sleep() {
        return name + " спить.";
    }

    // Абстрактний метод — обов'язковий для реалізації в конкретних нащадках
    public abstract String makeSound();
}