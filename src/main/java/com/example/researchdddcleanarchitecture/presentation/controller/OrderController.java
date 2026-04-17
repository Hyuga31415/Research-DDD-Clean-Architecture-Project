package com.example.researchdddcleanarchitecture.presentation.controller;

import com.example.researchdddcleanarchitecture.application.dto.OrderRequest;
import com.example.researchdddcleanarchitecture.application.dto.OrderResponse;
import com.example.researchdddcleanarchitecture.application.usecase.OrderUseCase;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/orders")
public class OrderController {
    private final OrderUseCase orderUseCase;

    public OrderController(OrderUseCase orderUseCase) {
        this.orderUseCase = orderUseCase;
    }

    @PostMapping
    public OrderResponse create(@RequestBody OrderRequest request) {
        return orderUseCase.createOrder(request);
    }

    @GetMapping("/{id}")
    public OrderResponse getOne(@PathVariable UUID id) {
        return orderUseCase.getOrder(id);
    }

    @GetMapping
    public List<OrderResponse> getAll() {
        return orderUseCase.getAllOrders();
    }

    @PutMapping("/{id}")
    public OrderResponse update(@PathVariable UUID id, @RequestBody OrderRequest request) {
        return orderUseCase.updateOrder(id, request);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        orderUseCase.deleteOrder(id);
        return ResponseEntity.noContent().build();
    }
}