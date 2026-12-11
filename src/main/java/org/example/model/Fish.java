package org.example.model;

public class Fish extends Animal {

    public Fish(String name) {
        super(name);
    }

    @Override
    public String makeSound() {
        return name + " мовчить та пускає бульбашки.";
    }
}