package com.codetest.ordermanagement.api.mapper;

import com.codetest.ordermanagement.api.dto.CreateOrderDto;
import com.codetest.ordermanagement.api.dto.OrderDto;
import com.codetest.ordermanagement.core.domain.Order;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring", uses = {ProductMapper.class} )
public interface OrderMapper {

    OrderDto toDto(Order order);

    List<OrderDto> toDtoList(List<Order> orders);

    Order fromDto(CreateOrderDto createOrderDto);
}
