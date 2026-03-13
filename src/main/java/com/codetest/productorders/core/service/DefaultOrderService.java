package com.codetest.productorders.core.service;

import com.codetest.productorders.core.db.OrderRepository;
import com.codetest.productorders.core.domain.Order;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class DefaultOrderService implements OrderService {

    private final OrderRepository orderRepository;

    public DefaultOrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    @Override
    public Iterable<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    @Override
    public Optional<Order> getOrderById(Long id) {
        return orderRepository.findById(id);
    }

    @Override
    public Order createOrder(Order order) {
        return orderRepository.save(order);
    }
}
