package com.ecommerce.project.service;

import com.ecommerce.project.model.Order;

import java.util.List;

public interface OrderService {

    Order createOrder(Long userId);

    Order getOrderById(Long orderId);

    List<Order> getOrdersByUser(Long userId);

    void cancelOrder(Long orderId);
}