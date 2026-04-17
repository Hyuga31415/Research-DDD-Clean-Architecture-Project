package com.example.researchdddcleanarchitecture.application.dto;

import java.math.BigDecimal;

public record OrderRequest(String productName, int quantity, BigDecimal price) {}

