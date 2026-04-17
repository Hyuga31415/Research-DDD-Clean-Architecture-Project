package com.example.researchdddcleanarchitecture.application.usecase;

import com.example.researchdddcleanarchitecture.application.dto.OrderRequest;
import com.example.researchdddcleanarchitecture.application.dto.OrderResponse;
import com.example.researchdddcleanarchitecture.domain.model.Order;
import com.example.researchdddcleanarchitecture.domain.repository.OrderRepository;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

public class OrderService implements OrderUseCase {
    private final OrderRepository orderRepository;

    public OrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    @Override
    public OrderResponse createOrder(OrderRequest request) {
        Order order = new Order(request.productName(), request.quantity(), request.price());
        orderRepository.save(order);
        return mapToResponse(order);
    }

    @Override
    public OrderResponse updateOrder(UUID id, OrderRequest request) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found"));
        order.updateDetails(request.productName(), request.quantity(), request.price());
        orderRepository.save(order);
        return mapToResponse(order);
    }

    @Override
    public OrderResponse getOrder(UUID id) {
        return orderRepository.findById(id)
                .map(this::mapToResponse)
                .orElseThrow(() -> new RuntimeException("Order not found"));
    }

    @Override
    public List<OrderResponse> getAllOrders() {
        return orderRepository.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public void deleteOrder(UUID id) {
        orderRepository.deleteById(id);
    }

    private OrderResponse mapToResponse(Order order) {
        return new OrderResponse(order.getId(), order.getProductName(),
                order.getQuantity(), order.getPrice(), order.getStatus());
    }
}