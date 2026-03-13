package com.codetest.productorders.api.dto;

import com.codetest.productorders.core.domain.Product;

import java.math.BigDecimal;
import java.util.List;

public record OrderDto(Long id, String orderNumber, BigDecimal totalPrice, List<Product> products) {
}
