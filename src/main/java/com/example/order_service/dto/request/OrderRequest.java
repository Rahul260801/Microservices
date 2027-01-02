package com.example.order_service.dto.request;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.util.List;

public record OrderRequest (
        @NotNull(message = "user Id is required")
        @Positive(message = "User Id must be positive")
        Long userId,
        @NotEmpty(message = "Order must contain atlest 1 item")
        List<@Valid OrderItemRequest> items
){

}
