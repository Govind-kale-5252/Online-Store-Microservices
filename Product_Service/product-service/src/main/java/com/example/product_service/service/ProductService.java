package com.example.product_service.service;

import com.example.product_service.dto.ProductRequestDto;
import com.example.product_service.dto.ProductResponseDto;
import com.example.product_service.dto.ProductUpdateDto;
import java.util.List;

public interface ProductService {
    
     
    ProductResponseDto createProduct(ProductRequestDto productRequestDto);
  
    List<ProductResponseDto> getAllProducts();
   
    ProductResponseDto getProductById(Long id);
   
    List<ProductResponseDto> getProductsByCategory(String category);
   
    ProductResponseDto updateProduct(Long id, ProductUpdateDto productUpdateDto);
  
    void deleteProduct(Long id);
}