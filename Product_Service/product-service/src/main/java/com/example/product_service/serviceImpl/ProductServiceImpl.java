package com.example.product_service.serviceImpl;

import com.example.product_service.dao.ProductDao;
import com.example.product_service.dto.ProductRequestDto;
import com.example.product_service.dto.ProductResponseDto;
import com.example.product_service.dto.ProductUpdateDto;
import com.example.product_service.entities.Product;
import com.example.product_service.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProductServiceImpl implements ProductService {
    
    @Autowired
    private ProductDao productDao;
    
    // Convert Entity to Response DTO
    private ProductResponseDto convertToResponseDto(Product product) {
        ProductResponseDto responseDto = new ProductResponseDto();
        responseDto.setId(product.getId());
        responseDto.setName(product.getName());
        responseDto.setDescription(product.getDescription());
        responseDto.setPrice(product.getPrice());
        responseDto.setCategory(product.getCategory());
        responseDto.setStockQuantity(product.getStockQuantity());
        responseDto.setCreatedAt(product.getCreatedAt());
        return responseDto;
    }
    
    // Convert Request DTO to Entity
    private Product convertToEntity(ProductRequestDto requestDto) {
        Product product = new Product();
        product.setName(requestDto.getName());
        product.setDescription(requestDto.getDescription());
        product.setPrice(requestDto.getPrice());
        product.setCategory(requestDto.getCategory());
        product.setStockQuantity(requestDto.getStockQuantity());
        product.setCreatedAt(LocalDateTime.now());
        return product;
    }
    
    @Override
    public ProductResponseDto createProduct(ProductRequestDto productRequestDto) {
        // Check if product with same name exists
        if (productDao.existsByName(productRequestDto.getName())) {
            throw new RuntimeException("Product with name '" + productRequestDto.getName() + "' already exists!");
        }
        
        Product product = convertToEntity(productRequestDto);
        Product savedProduct = productDao.save(product);
        return convertToResponseDto(savedProduct);
    }
    
    @Override
    public List<ProductResponseDto> getAllProducts() {
        return productDao.findAll()
                .stream()
                .map(this::convertToResponseDto)
                .collect(Collectors.toList());
    }
    
    @Override
    public ProductResponseDto getProductById(Long id) {
        Product product = productDao.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found with id: " + id));
        return convertToResponseDto(product);
    }
    
    @Override
    public List<ProductResponseDto> getProductsByCategory(String category) {
        return productDao.findByCategory(category)
                .stream()
                .map(this::convertToResponseDto)
                .collect(Collectors.toList());
    }
    
    @Override
    public ProductResponseDto updateProduct(Long id, ProductUpdateDto productUpdateDto) {
        Product existingProduct = productDao.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found with id: " + id));
        
        // Update only non-null fields
        if (productUpdateDto.getName() != null) {
            // Check if new name already exists (except current product)
            if (productDao.existsByName(productUpdateDto.getName()) && 
                !existingProduct.getName().equals(productUpdateDto.getName())) {
                throw new RuntimeException("Product with name '" + productUpdateDto.getName() + "' already exists!");
            }
            existingProduct.setName(productUpdateDto.getName());
        }
        
        if (productUpdateDto.getDescription() != null) {
            existingProduct.setDescription(productUpdateDto.getDescription());
        }
        
        if (productUpdateDto.getPrice() != null) {
            existingProduct.setPrice(productUpdateDto.getPrice());
        }
        
        if (productUpdateDto.getCategory() != null) {
            existingProduct.setCategory(productUpdateDto.getCategory());
        }
        
        if (productUpdateDto.getStockQuantity() != null) {
            existingProduct.setStockQuantity(productUpdateDto.getStockQuantity());
        }
        
        Product updatedProduct = productDao.save(existingProduct);
        return convertToResponseDto(updatedProduct);
    }
    
    @Override
    public void deleteProduct(Long id) {
        if (!productDao.existsById(id)) {
            throw new RuntimeException("Product not found with id: " + id);
        }
        productDao.deleteById(id);
    }
}