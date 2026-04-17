package com.example.researchdddcleanarchitecture.infrastructure.persistence.impl;

import com.example.researchdddcleanarchitecture.domain.model.Order;
import com.example.researchdddcleanarchitecture.domain.repository.OrderRepository;
import com.example.researchdddcleanarchitecture.infrastructure.persistence.entity.OrderJpaEntity;
import com.example.researchdddcleanarchitecture.infrastructure.persistence.repository.SpringDataOrderRepository;
import org.springframework.stereotype.Component;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Component
public class OrderRepositoryImpl implements OrderRepository {
    private final SpringDataOrderRepository jpaRepository;

    public OrderRepositoryImpl(SpringDataOrderRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public void save(Order order) {
        OrderJpaEntity entity = new OrderJpaEntity();
        entity.setId(order.getId());
        entity.setProductName(order.getProductName());
        entity.setQuantity(order.getQuantity());
        entity.setPrice(order.getPrice());
        entity.setStatus(order.getStatus());
        jpaRepository.save(entity);
    }

    @Override
    public Optional<Order> findById(UUID id) {
        return jpaRepository.findById(id).map(this::mapToDomain);
    }

    @Override
    public List<Order> findAll() {
        return jpaRepository.findAll().stream().map(this::mapToDomain).collect(Collectors.toList());
    }

    @Override
    public void deleteById(UUID id) {
        jpaRepository.deleteById(id);
    }

    private Order mapToDomain(OrderJpaEntity entity) {
        return new Order(entity.getId(), entity.getProductName(),
                entity.getQuantity(), entity.getPrice(), entity.getStatus());
    }
}
