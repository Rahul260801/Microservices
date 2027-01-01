package com.example.product_service.dto;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public record ProductRequestDto(
        @NotBlank(message = "product name is required")
        @Size(max = 150,message = "product name cannot exceed 150 characters")
        String name,
        @NotBlank(message = "sku is required")
        @Size(max = 50)
        String sku,
        @NotBlank(message = "Description is required")
        String description,
        @NotNull(message = "price is required")
        @DecimalMin(value = "0.01",message = "price must be greater than 0")
        @Digits(integer = 10,fraction = 2,message = "price must have upto 10 integer digits and 2 decimal places")
        BigDecimal price,
        @NotNull(message = "stockQuantity is required")
        @PositiveOrZero(message = "quantity cannot be negative")
        Integer stockQuantity
) {

}
