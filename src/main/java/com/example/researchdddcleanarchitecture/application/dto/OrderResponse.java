package com.example.researchdddcleanarchitecture.application.dto;

import java.math.BigDecimal;
import java.util.UUID;

public record OrderResponse(UUID id, String productName, int quantity, BigDecimal price, String status) {}
