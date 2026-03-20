package com.example.order_service.service;

import com.example.order_service.dto.OrderRequestDto;
import com.example.order_service.dto.OrderResponseDto;
import com.example.order_service.dto.OrderUpdateDto;
import java.util.List;

public interface OrderService {
    
    
    OrderResponseDto createOrder(OrderRequestDto orderRequestDto);
   
    List<OrderResponseDto> getAllOrders();
   
    OrderResponseDto getOrderById(Long id);
  
    List<OrderResponseDto> getOrdersByUserId(Long userId);
   
    List<OrderResponseDto> getOrdersByProductId(Long productId);
   
    List<OrderResponseDto> getOrdersByStatus(String status);
  
    OrderResponseDto updateOrder(Long id, OrderUpdateDto orderUpdateDto);
   
    void deleteOrder(Long id);
}