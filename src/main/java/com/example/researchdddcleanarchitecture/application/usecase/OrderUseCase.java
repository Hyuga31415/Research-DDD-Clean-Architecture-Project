package com.example.researchdddcleanarchitecture.application.usecase;

import com.example.researchdddcleanarchitecture.application.dto.OrderRequest;
import com.example.researchdddcleanarchitecture.application.dto.OrderResponse;

import java.util.List;
import java.util.UUID;

public interface OrderUseCase {
    OrderResponse createOrder(OrderRequest request);
    OrderResponse updateOrder(UUID id, OrderRequest request);
    OrderResponse getOrder(UUID id);
    List<OrderResponse> getAllOrders();
    void deleteOrder(UUID id);
}
