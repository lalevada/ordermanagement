package com.codetest.productorders.api.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;

import java.math.BigDecimal;

@Data
@Getter
@AllArgsConstructor
public class ProductDto {

    private final Long id;
    private final String name;
    private final BigDecimal price;
}
