package com.example.product_service.entities;
 

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "products")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Product {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id")
	private Long id;
	
	@NotBlank(message = "Product name is required")
	@Column(name = "name", nullable = false, length = 100)
	private String name;
	
	@NotBlank(message = "Description is required")
	@Column(name = "description", nullable = false, length = 500)
	private String description;
	
	@NotNull(message = "Price is required")
	@Positive(message = "Price must be positive")
	@Column(name = "price", nullable = false)
	private Double price;
	
	@NotBlank(message = "Category is required")
	@Column(name = "category", nullable = false, length = 50)
	private String category;
	
	@Column(name = "stock_quantity")
	private Integer stockQuantity;
	
	@Column(name = "created_at")
	private LocalDateTime createdAt;
	
	@PrePersist
	public void prePersist() {
		createdAt = LocalDateTime.now();
		if (stockQuantity == null) {
			stockQuantity = 0;
		}
	}
}