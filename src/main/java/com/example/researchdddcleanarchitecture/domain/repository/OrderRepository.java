package com.example.researchdddcleanarchitecture.domain.repository;

import com.example.researchdddcleanarchitecture.domain.model.Order;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface OrderRepository {
    void save(Order order);
    Optional<Order> findById(UUID id);
    List<Order> findAll();
    void deleteById(UUID id);
}

