package com.codetest.ordermanagement.core.service;

import com.codetest.ordermanagement.core.db.OrderRepository;
import com.codetest.ordermanagement.core.domain.Order;
import com.codetest.ordermanagement.core.domain.Product;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Service
public class DefaultOrderService implements OrderService {

    private static final Logger log = LoggerFactory.getLogger(DefaultOrderService.class);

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
        Order saved = orderRepository.save(order);
        log.info("Order created: id={}, orderNumber={}", saved.getId(), saved.getOrderNumber());
        return saved;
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
