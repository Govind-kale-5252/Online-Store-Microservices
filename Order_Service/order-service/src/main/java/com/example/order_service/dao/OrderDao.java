package com.example.order_service.dao;

import com.example.order_service.entities.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface OrderDao extends JpaRepository<Order, Long> {
   
    List<Order> findByUserId(Long userId);
   
    List<Order> findByProductId(Long productId);
    
    List<Order> findByStatus(String status);
   
    Order findByOrderNumber(String orderNumber);
   
    boolean existsByOrderNumber(String orderNumber);
}