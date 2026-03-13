package com.codetest.productorders.core.service;

import com.codetest.productorders.core.domain.Order;

import java.util.Optional;

public interface OrderService {

    Iterable<Order> getAllOrders();

    Optional<Order> getOrderById(Long id);

    Order createOrder(Order order);
}
