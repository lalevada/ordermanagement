package com.codetest.productorders.api.dto;

import com.codetest.productorders.core.domain.Product;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;

import java.math.BigDecimal;
import java.util.List;

@Data
@Getter
@AllArgsConstructor
public class OrderDto {

    private final Long id;
    private final String orderNumber;
    private final BigDecimal totalPrice;
    private final List<Product> products;
}
