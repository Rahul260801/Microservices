package com.example.product_service.dto;

import java.math.BigDecimal;

public record ProductResponseDto(
        Long id,
        String name,
        String sku,
        String description,
        BigDecimal price,
        Integer stockQuantity
) {
}
