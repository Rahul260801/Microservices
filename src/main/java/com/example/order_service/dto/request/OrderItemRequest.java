package com.example.order_service.dto.request;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

public record OrderItemRequest(
        @NotNull(message = "product Id is required")
        @Positive(message = "Product Id must be positive")
        Long productId,
        @NotNull(message = "Quantity is required")
        @Positive(message = "Quantity must be greater than zero")
        Integer quantity,
        @NotNull(message = "unit price is required")
        @DecimalMin(value = "0.01",message = "Unit price must be greater than zero")
        @Digits(integer = 10,fraction = 2,message = "Unit price must have upto 10 integer digit and 2 decimal basis")
        BigDecimal unitPrice
){

}
