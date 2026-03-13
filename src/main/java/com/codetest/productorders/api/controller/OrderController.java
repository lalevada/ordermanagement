package com.codetest.productorders.api.controller;

import com.codetest.productorders.api.dto.OrderDto;
import com.codetest.productorders.api.mapper.OrderMapper;
import com.codetest.productorders.core.service.OrderService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class OrderController implements OrderApi {

    private final OrderMapper orderMapper;
    private final OrderService orderService;

    public OrderController(OrderService orderService, OrderMapper orderMapper) {
        this.orderService = orderService;
        this.orderMapper = orderMapper;
    }

    @Override
    public ResponseEntity<OrderDto> getOrder(@PathVariable Long id) {
        return orderService.getOrderById(id)
                           .map(order -> ResponseEntity.ok(orderMapper.toDto(order)))
                           .orElse(ResponseEntity.notFound().build());
    }
}