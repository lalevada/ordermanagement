package com.codetest.ordermanagement.api.dto;

import com.codetest.ordermanagement.api.validation.Domain;
import com.codetest.ordermanagement.api.validation.ProductExists;
import jakarta.validation.GroupSequence;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
@GroupSequence(value = {CreateOrderProductDto.class, Domain.class})
public class CreateOrderProductDto {

    @ProductExists(groups = Domain.class)
    @NotNull
    private Long id;
}
