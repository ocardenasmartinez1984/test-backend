package com.example.backend.product;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PositiveOrZero;

public record ProductRequest(

        @NotBlank(message = "name is required")
        String name,

        @PositiveOrZero(message = "price must be zero or greater")
        double price) {
}
