package com.codetest.ordermanagement.api.dto;

import com.codetest.ordermanagement.core.domain.Product;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.math.BigDecimal;
import java.util.List;

@Getter
@AllArgsConstructor
public class OrderDto {

    private final Long id;
    private final String orderNumber;
    private final BigDecimal totalPrice;
    private final List<Product> products;
}
