package org.example.model;

public class Bird extends Animal {

    public Bird(String name) {
        super(name);
    }

    @Override
    public String makeSound() {
        return name + " співає: цвірінь-цвірінь!";
    }
}