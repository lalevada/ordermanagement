package com.codetest.productorders.api.mapper;

import com.codetest.productorders.api.dto.CreateOrderDto;
import com.codetest.productorders.api.dto.OrderDto;
import com.codetest.productorders.core.domain.Order;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring", uses = {ProductMapper.class} )
public interface OrderMapper {

    OrderDto toDto(Order order);

    List<OrderDto> toDtoList(List<Order> orders);

    Order fromDto(CreateOrderDto createOrderDto);
}
