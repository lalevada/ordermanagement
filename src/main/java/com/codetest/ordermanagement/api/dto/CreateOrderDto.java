package com.codetest.ordermanagement.api.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.List;

@Getter
@AllArgsConstructor
public class CreateOrderDto {

    @NotNull
    private String orderNumber;

    @Valid
    @NotEmpty
    private List<CreateOrderProductDto> products;
}
