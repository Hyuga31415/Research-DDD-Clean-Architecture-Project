package com.example.researchdddcleanarchitecture.infrastructure.config;

import com.example.researchdddcleanarchitecture.application.usecase.OrderUseCase;
import com.example.researchdddcleanarchitecture.application.usecase.OrderService;
import com.example.researchdddcleanarchitecture.domain.repository.OrderRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DomainConfig {
    @Bean
    public OrderUseCase orderUseCase(OrderRepository orderRepository) {
        return new OrderService(orderRepository);
    }
}