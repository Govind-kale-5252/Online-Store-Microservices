package com.example.order_service.controller;

import com.example.order_service.dto.OrderRequestDto;
import com.example.order_service.dto.OrderResponseDto;
import com.example.order_service.dto.OrderUpdateDto;
import com.example.order_service.service.OrderService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
@CrossOrigin(origins = "*")
public class OrderController {
    
    @Autowired
    private OrderService orderService;
    
    // CREATE - POST /api/orders
    @PostMapping("/add")
    public ResponseEntity<OrderResponseDto> createOrder(@Valid @RequestBody OrderRequestDto orderRequestDto) {
        OrderResponseDto createdOrder = orderService.createOrder(orderRequestDto);
        return new ResponseEntity<>(createdOrder, HttpStatus.CREATED);
    }
    
    // READ ALL - GET /api/orders
    @GetMapping("/all")
    public ResponseEntity<List<OrderResponseDto>> getAllOrders() {
        List<OrderResponseDto> orders = orderService.getAllOrders();
        return ResponseEntity.ok(orders);
    }
    
    // READ BY ID - GET /api/orders/{id}
    @GetMapping("/{id}")
    public ResponseEntity<OrderResponseDto> getOrderById(@PathVariable Long id) {
        OrderResponseDto order = orderService.getOrderById(id);
        return ResponseEntity.ok(order);
    }
    
    // READ BY USER ID - GET /api/orders/user/{userId}
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<OrderResponseDto>> getOrdersByUserId(@PathVariable Long userId) {
        List<OrderResponseDto> orders = orderService.getOrdersByUserId(userId);
        return ResponseEntity.ok(orders);
    }
    
    // READ BY PRODUCT ID - GET /api/orders/product/{productId}
    @GetMapping("/product/{productId}")
    public ResponseEntity<List<OrderResponseDto>> getOrdersByProductId(@PathVariable Long productId) {
        List<OrderResponseDto> orders = orderService.getOrdersByProductId(productId);
        return ResponseEntity.ok(orders);
    }
    
    // READ BY STATUS - GET /api/orders/status/{status}
    @GetMapping("/status/{status}")
    public ResponseEntity<List<OrderResponseDto>> getOrdersByStatus(@PathVariable String status) {
        List<OrderResponseDto> orders = orderService.getOrdersByStatus(status);
        return ResponseEntity.ok(orders);
    }
    
    // UPDATE - PUT /api/orders/{id}
    @PutMapping("/{id}")
    public ResponseEntity<OrderResponseDto> updateOrder(
            @PathVariable Long id, 
            @Valid @RequestBody OrderUpdateDto orderUpdateDto) {
        OrderResponseDto updatedOrder = orderService.updateOrder(id, orderUpdateDto);
        return ResponseEntity.ok(updatedOrder);
    }
    
    // DELETE - DELETE /api/orders/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteOrder(@PathVariable Long id) {
        orderService.deleteOrder(id);
        return ResponseEntity.ok("Order deleted successfully");
    }
}