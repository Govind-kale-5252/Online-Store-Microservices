package com.example.product_service.dto;

import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductUpdateDto {
    
    private String name;
    private String description;
    
    @Positive(message = "Price must be positive")
    private Double price;
    
    private String category;
    
    @Positive(message = "Stock quantity must be positive")
    private Integer stockQuantity;
}