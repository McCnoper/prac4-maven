package org.example.service;

public class PrefixNumberGenerator implements NumberGenerator {
    private final String prefix;
    private int current = 100;

    public PrefixNumberGenerator(String prefix) {
        this.prefix = prefix;
    }

    @Override
    public String nextNumber() {
        current++;
        return prefix + "-" + current;
    }
}