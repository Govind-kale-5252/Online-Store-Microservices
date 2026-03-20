package com.example.order_service.dto;

import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderUpdateDto {
    
    private String orderNumber;
    private Long userId;
    private Long productId;
    
    @Positive(message = "Quantity must be positive")
    private Integer quantity;
    
    private String status;
}