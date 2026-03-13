package com.codetest.productorders.core.service;

import com.codetest.productorders.core.db.OrderRepository;
import com.codetest.productorders.core.domain.Order;
import com.codetest.productorders.core.domain.Product;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Service
public class DefaultOrderService implements OrderService {

    private final OrderRepository orderRepository;

    public DefaultOrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    @Override
    public List<Order> getAllOrders() {
        List<Order> orders = (List<Order>) orderRepository.findAll();
        orders.forEach(this::calculateTotalPrice);

        return orders;
    }

    @Override
    public Optional<Order> getOrderById(Long id) {
        return orderRepository.findById(id).map(this::calculateTotalPrice);
    }

    @Override
    public Order createOrder(Order order) {
        return orderRepository.save(order);
    }

    Order calculateTotalPrice(Order order) {
        if (order != null) {
            BigDecimal totalPrice = order.getProducts().stream().map(Product::getPrice)
                    .filter(Objects::nonNull)
                    .reduce(BigDecimal.ZERO, BigDecimal::add);
            order.setTotalPrice(totalPrice);
        }

        return order;
    }
}
