package com.example.order_service.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderResponseDto {
    
    private Long id;
    private String orderNumber;
    private Long userId;
    private Long productId;
    private Integer quantity;
    private Double totalAmount;
    private String status;
    private LocalDateTime orderDate;
}