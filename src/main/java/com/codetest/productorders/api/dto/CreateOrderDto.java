package com.codetest.productorders.api.dto;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.List;

@Getter
@AllArgsConstructor
public class CreateOrderDto {

    @NotNull
    private String orderNumber;

    private List<CreateOrderProductDto> products;
}
