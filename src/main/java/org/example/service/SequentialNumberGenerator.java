package org.example.service;

public class SequentialNumberGenerator implements NumberGenerator {
    private int current = 0;

    @Override
    public String nextNumber() {
        current++;
        return String.valueOf(current);
    }
}