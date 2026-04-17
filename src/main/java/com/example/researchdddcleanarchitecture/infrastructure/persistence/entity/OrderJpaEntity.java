package com.example.researchdddcleanarchitecture.infrastructure.persistence.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data; // Dùng Lombok tạo getter/setter
import java.math.BigDecimal;
import java.util.UUID;

@Entity
@Table(name = "orders")
@Data
public class OrderJpaEntity {
    @Id
    private UUID id;
    private String productName;
    private int quantity;
    private BigDecimal price;
    private String status;
}
