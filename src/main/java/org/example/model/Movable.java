package org.example.model;

public interface Movable {
    void move(int distance);

    default String status() {
        return "Movable: рух готовий";
    }
}