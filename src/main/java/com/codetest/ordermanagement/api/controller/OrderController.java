package com.codetest.ordermanagement.api.controller;

import com.codetest.ordermanagement.api.dto.CreateOrderDto;
import com.codetest.ordermanagement.api.dto.OrderDto;
import com.codetest.ordermanagement.api.mapper.OrderMapper;
import com.codetest.ordermanagement.core.service.OrderService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class OrderController implements OrderApi {

    private final OrderMapper orderMapper;
    private final OrderService orderService;

    public OrderController(OrderService orderService, OrderMapper orderMapper) {
        this.orderService = orderService;
        this.orderMapper = orderMapper;
    }

    @Override
    public ResponseEntity<List<OrderDto>> getAllOrders() {
        return ResponseEntity.ok(orderMapper.toDtoList(orderService.getAllOrders()));
    }

    @Override
    public ResponseEntity<OrderDto> getOrder(@PathVariable Long id) {
        return orderService.getOrderById(id)
                           .map(order -> ResponseEntity.ok(orderMapper.toDto(order)))
                           .orElse(ResponseEntity.notFound().build());
    }

    @Override
    public ResponseEntity<OrderDto> createOrder(@RequestBody CreateOrderDto createOrderDto) {
        var savedOrder = orderService.createOrder(orderMapper.fromDto(createOrderDto));

        return ResponseEntity.status(HttpStatus.CREATED).body(orderMapper.toDto(savedOrder));
    }
}