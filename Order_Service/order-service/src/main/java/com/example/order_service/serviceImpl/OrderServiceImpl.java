package com.example.order_service.serviceImpl;

import com.example.order_service.dao.OrderDao;
import com.example.order_service.dto.OrderRequestDto;
import com.example.order_service.dto.OrderResponseDto;
import com.example.order_service.dto.OrderUpdateDto;
import com.example.order_service.entities.Order;
import com.example.order_service.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class OrderServiceImpl implements OrderService {
    
    @Autowired
    private OrderDao orderDao;
    
    // Convert Entity to Response DTO
    private OrderResponseDto convertToResponseDto(Order order) {
        OrderResponseDto responseDto = new OrderResponseDto();
        responseDto.setId(order.getId());
        responseDto.setOrderNumber(order.getOrderNumber());
        responseDto.setUserId(order.getUserId());
        responseDto.setProductId(order.getProductId());
        responseDto.setQuantity(order.getQuantity());
        responseDto.setTotalAmount(order.getTotalAmount());
        responseDto.setStatus(order.getStatus());
        responseDto.setOrderDate(order.getOrderDate());
        return responseDto;
    }
    
    // Convert Request DTO to Entity
    private Order convertToEntity(OrderRequestDto requestDto) {
        Order order = new Order();
        order.setOrderNumber(requestDto.getOrderNumber());
        order.setUserId(requestDto.getUserId());
        order.setProductId(requestDto.getProductId());
        order.setQuantity(requestDto.getQuantity());
        
        // Calculate total amount (price would come from Product Service in real app)
        // For now, using a placeholder calculation
        Double pricePerUnit = 100.0; // This should come from Product Service
        order.setTotalAmount(pricePerUnit * requestDto.getQuantity());
        
        order.setStatus(requestDto.getStatus() != null ? requestDto.getStatus() : "PENDING");
        order.setOrderDate(LocalDateTime.now());
        return order;
    }
    
    @Override
    public OrderResponseDto createOrder(OrderRequestDto orderRequestDto) {
        // Check if order with same order number exists
        if (orderDao.existsByOrderNumber(orderRequestDto.getOrderNumber())) {
            throw new RuntimeException("Order with number '" + orderRequestDto.getOrderNumber() + "' already exists!");
        }
        
        Order order = convertToEntity(orderRequestDto);
        Order savedOrder = orderDao.save(order);
        return convertToResponseDto(savedOrder);
    }
    
    @Override
    public List<OrderResponseDto> getAllOrders() {
        return orderDao.findAll()
                .stream()
                .map(this::convertToResponseDto)
                .collect(Collectors.toList());
    }
    
    @Override
    public OrderResponseDto getOrderById(Long id) {
        Order order = orderDao.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found with id: " + id));
        return convertToResponseDto(order);
    }
    
    @Override
    public List<OrderResponseDto> getOrdersByUserId(Long userId) {
        return orderDao.findByUserId(userId)
                .stream()
                .map(this::convertToResponseDto)
                .collect(Collectors.toList());
    }
    
    @Override
    public List<OrderResponseDto> getOrdersByProductId(Long productId) {
        return orderDao.findByProductId(productId)
                .stream()
                .map(this::convertToResponseDto)
                .collect(Collectors.toList());
    }
    
    @Override
    public List<OrderResponseDto> getOrdersByStatus(String status) {
        return orderDao.findByStatus(status)
                .stream()
                .map(this::convertToResponseDto)
                .collect(Collectors.toList());
    }
    
    @Override
    public OrderResponseDto updateOrder(Long id, OrderUpdateDto orderUpdateDto) {
        Order existingOrder = orderDao.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found with id: " + id));
        
        // Update only non-null fields
        if (orderUpdateDto.getOrderNumber() != null) {
            // Check if new order number already exists (except current order)
            Order orderWithNumber = orderDao.findByOrderNumber(orderUpdateDto.getOrderNumber());
            if (orderWithNumber != null && !orderWithNumber.getId().equals(id)) {
                throw new RuntimeException("Order with number '" + orderUpdateDto.getOrderNumber() + "' already exists!");
            }
            existingOrder.setOrderNumber(orderUpdateDto.getOrderNumber());
        }
        
        if (orderUpdateDto.getUserId() != null) {
            existingOrder.setUserId(orderUpdateDto.getUserId());
        }
        
        if (orderUpdateDto.getProductId() != null) {
            existingOrder.setProductId(orderUpdateDto.getProductId());
        }
        
        if (orderUpdateDto.getQuantity() != null) {
            existingOrder.setQuantity(orderUpdateDto.getQuantity());
            // Recalculate total amount
            Double pricePerUnit = 100.0; // This should come from Product Service
            existingOrder.setTotalAmount(pricePerUnit * orderUpdateDto.getQuantity());
        }
        
        if (orderUpdateDto.getStatus() != null) {
            existingOrder.setStatus(orderUpdateDto.getStatus());
        }
        
        Order updatedOrder = orderDao.save(existingOrder);
        return convertToResponseDto(updatedOrder);
    }
    
    @Override
    public void deleteOrder(Long id) {
        if (!orderDao.existsById(id)) {
            throw new RuntimeException("Order not found with id: " + id);
        }
        orderDao.deleteById(id);
    }
}