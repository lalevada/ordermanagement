package com.codetest.productorders.api.mapper;

import com.codetest.productorders.api.dto.ProductDto;
import com.codetest.productorders.core.domain.Product;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ProductMapper {

    ProductDto toDto(Product product);

    List<ProductDto> toDtoList(List<Product> products);
}
