package com.ecommerce.project.controller;

import com.ecommerce.project.model.Order;
import com.ecommerce.project.service.OrderService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @PostMapping("/public/users/{userId}/orders")
    public ResponseEntity<Order> createOrder(
            @PathVariable Long userId) {

        Order order =
                orderService.createOrder(userId);

        return new ResponseEntity<>(
                order,
                HttpStatus.CREATED
        );
    }

    @GetMapping("/public/orders/{orderId}")
    public ResponseEntity<Order> getOrderById(
            @PathVariable Long orderId) {

        return ResponseEntity.ok(
                orderService.getOrderById(orderId)
        );
    }

    @GetMapping("/public/users/{userId}/orders")
    public ResponseEntity<List<Order>> getUserOrders(
            @PathVariable Long userId) {

        return ResponseEntity.ok(
                orderService.getOrdersByUser(userId)
        );
    }

    @PutMapping("/public/orders/{orderId}/cancel")
    public ResponseEntity<String> cancelOrder(
            @PathVariable Long orderId) {

        orderService.cancelOrder(orderId);

        return ResponseEntity.ok(
                "Order cancelled successfully"
        );
    }
}