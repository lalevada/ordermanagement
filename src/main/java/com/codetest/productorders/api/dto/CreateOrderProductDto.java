package com.codetest.productorders.api.dto;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class CreateOrderProductDto {

    @NotNull
    private Long id;
}
