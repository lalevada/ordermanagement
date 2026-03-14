package com.codetest.ordermanagement.api.dto;

import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.math.BigDecimal;


@Getter
@AllArgsConstructor
public class CreateProductDto {

    @NotEmpty
    private String name;

    @NotNull
    @Digits(integer = 10, fraction = 2, message = "Price must have a maximum of 2 decimal places and up to 10 integer digits")
    private BigDecimal price;
}
