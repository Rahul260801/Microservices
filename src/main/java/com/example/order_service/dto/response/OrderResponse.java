package com.example.order_service.dto.response;

import com.example.order_service.enums.OrderStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public record OrderResponse(
        Long id,
        Long userId,
        List<OrderItemResponse> items,
        BigDecimal totalAmt,
        OrderStatus status,
        LocalDateTime createdAt

) {
}
