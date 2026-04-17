package com.example.researchdddcleanarchitecture.domain.model;

import java.math.BigDecimal;
import java.util.UUID;

public class Order {
    private final UUID id;
    private String productName;
    private int quantity;
    private BigDecimal price;
    private String status;

    // Tạo mới
    public Order(String productName, int quantity, BigDecimal price) {
        validateQuantity(quantity);
        this.id = UUID.randomUUID();
        this.productName = productName;
        this.quantity = quantity;
        this.price = price;
        this.status = "CREATED";
    }

    // Tái tạo từ DB
    public Order(UUID id, String productName, int quantity, BigDecimal price, String status) {
        this.id = id;
        this.productName = productName;
        this.quantity = quantity;
        this.price = price;
        this.status = status;
    }

    // Logic nghiệp vụ: Cập nhật thông tin
    public void updateDetails(String productName, int quantity, BigDecimal price) {
        validateQuantity(quantity);
        this.productName = productName;
        this.quantity = quantity;
        this.price = price;
    }

    public void complete() {
        this.status = "COMPLETED";
    }

    private void validateQuantity(int quantity) {
        if (quantity <= 0) throw new IllegalArgumentException("Quantity must be > 0");
    }

    // Getters
    public UUID getId() { return id; }
    public String getProductName() { return productName; }
    public int getQuantity() { return quantity; }
    public BigDecimal getPrice() { return price; }
    public String getStatus() { return status; }
}

