package org.example.model;

public interface Feedable {
    void feed(String food);

    default String status() {
        return "Feedable: годування готове";
    }
}