package com.example.researchdddcleanarchitecture.infrastructure.config;

import com.example.researchdddcleanarchitecture.application.dto.OrderRequest;
import com.example.researchdddcleanarchitecture.application.usecase.OrderUseCase;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;

@Configuration
public class DataSeeder {

    @Bean
    public CommandLineRunner initData(OrderUseCase orderUseCase) {
        return args -> {
            // Kiểm tra xem đã có dữ liệu chưa (tránh tạo trùng nếu cấu hình DB khác)
            if (orderUseCase.getAllOrders().isEmpty()) {
                System.out.println("--- Đang khởi tạo dữ liệu mẫu... ---");

                orderUseCase.createOrder(new OrderRequest("MacBook Pro M3", 1, new BigDecimal("2500.00")));
                orderUseCase.createOrder(new OrderRequest("iPhone 15 Pro Max", 2, new BigDecimal("1200.50")));
                orderUseCase.createOrder(new OrderRequest("Bàn phím cơ Keychron Q1", 5, new BigDecimal("150.00")));
                orderUseCase.createOrder(new OrderRequest("Chuột Logitech MX Master 3S", 3, new BigDecimal("99.99")));

                System.out.println("--- Đã tạo xong 4 đơn hàng mẫu! ---");
            }
        };
    }
}