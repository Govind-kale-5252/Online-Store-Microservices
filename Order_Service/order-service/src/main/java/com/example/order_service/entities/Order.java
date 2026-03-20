package com.example.order_service.entities;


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
@Table(name = "orders")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Order {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id")
	private Long id;
	
	@NotBlank(message = "Order number is required")
	@Column(name = "order_number", nullable = false, unique = true, length = 50)
	private String orderNumber;
	
	@NotNull(message = "User ID is required")
	@Column(name = "user_id", nullable = false)
	private Long userId;  // Stores user ID from User Service
	
	@NotNull(message = "Product ID is required")
	@Column(name = "product_id", nullable = false)
	private Long productId;  // Stores product ID from Product Service
	
	@NotNull(message = "Quantity is required")
	@Positive(message = "Quantity must be positive")
	@Column(name = "quantity", nullable = false)
	private Integer quantity;
	
	@NotNull(message = "Total amount is required")
	@Positive(message = "Total amount must be positive")
	@Column(name = "total_amount", nullable = false)
	private Double totalAmount;
	
	@Column(name = "status", length = 20)
	private String status; // PENDING, CONFIRMED, SHIPPED, DELIVERED, CANCELLED
	
	@Column(name = "order_date")
	private LocalDateTime orderDate;
	
	@PrePersist
	public void prePersist() {
		orderDate = LocalDateTime.now();
		if (status == null) {
			status = "PENDING";
		}
	}
}