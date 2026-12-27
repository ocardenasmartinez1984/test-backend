package com.example.backend.product;

import java.time.Instant;

public record Product(Long id, String name, double price, Instant createdAt) {

    public Product withId(Long newId) {
        return new Product(newId, name, price, createdAt);
    }
}
