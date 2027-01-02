package com.example.order_service.service;

import com.example.order_service.dto.request.OrderItemRequest;
import com.example.order_service.dto.request.OrderRequest;
import com.example.order_service.dto.response.OrderItemResponse;
import com.example.order_service.dto.response.OrderResponse;
import com.example.order_service.entity.Order;
import com.example.order_service.entity.OrderItem;
import com.example.order_service.enums.OrderStatus;
import com.example.order_service.exception.OrderNotFoundException;
import com.example.order_service.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class OrderService {
    private final OrderRepository orderRepository;
    @Transactional
    public OrderResponse createOrder(OrderRequest request){
        Order order = new Order();
        order.setUserId(request.userId());
        order.setOrderStatus(OrderStatus.Pending);
        order.setCreatedAt(LocalDateTime.now());
        BigDecimal totalAmt = BigDecimal.ZERO;
        for (OrderItemRequest itemRequest: request.items()){
            OrderItem item = new OrderItem();
            item.setProductId(itemRequest.productId());
            item.setQuantity(itemRequest.quantity());
            item.setUnitPrice(itemRequest.unitPrice());
            BigDecimal lineTotal = itemRequest.unitPrice().multiply(BigDecimal.valueOf(itemRequest.quantity()));
            item.setLineTotal(lineTotal);
            order.addItem(item);
            totalAmt=totalAmt.add(lineTotal);
        }
        order.setTotalAmount(totalAmt);
        Order saveOrder = orderRepository.save(order);
        return mapToResponse(saveOrder);
    }

    public List<OrderResponse> getAll(){
        return orderRepository.findAll().stream().map(this::mapToResponse).toList();
    }

    public OrderResponse getOrderById(Long id){
        Order order = orderRepository.findById(id).orElseThrow(()-> new OrderNotFoundException("Order not found"));
        return mapToResponse(order);
    }

    @Transactional
    public OrderResponse updateOrder(Long id,OrderStatus status){
        Order order = orderRepository.findById(id).orElseThrow(()->new OrderNotFoundException("order not found"));
        order.setOrderStatus(status);
        return mapToResponse(order);
    }

    private OrderResponse mapToResponse(Order order){
        List<OrderItemResponse> itemResponse = order.getItems().stream().map(item-> new OrderItemResponse(
                item.getProductId(),
                item.getQuantity(),
                item.getUnitPrice(),
                item.getLineTotal()
        )).toList();
        return new OrderResponse(order.getId(),order.getUserId(),itemResponse,order.getTotalAmount(),order.getOrderStatus(),
                order.getCreatedAt());
    }
}
