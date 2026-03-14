package com.codetest.ordermanagement.api.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.math.BigDecimal;

@Getter
@AllArgsConstructor
public class ProductDto {

    private final Long id;
    private final String name;
    private final BigDecimal price;
}
