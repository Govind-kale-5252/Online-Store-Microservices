package com.example.product_service.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.product_service.entities.Product;

@Repository
public interface ProductDao extends JpaRepository<Product, Long> {


	List<Product> findByCategory(String category);
    
    boolean existsByName(String name);
}
