package com.codetest.productorders.api.mapper;

import com.codetest.productorders.api.dto.CreateOrderProductDto;
import com.codetest.productorders.api.dto.ProductDto;
import com.codetest.productorders.core.domain.Product;
import com.codetest.productorders.core.service.ProductService;
import org.mapstruct.Mapper;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

@Mapper(componentModel = "spring", uses = {ProductService.class})
public abstract class ProductMapper {

    @Autowired
    private ProductService productService;

    public abstract ProductDto toDto(Product product);

    public abstract List<ProductDto> toDtoList(List<Product> products);

    public abstract List<Product> fromDtoList(List<CreateOrderProductDto> dtoList);

    public Product fromDto(CreateOrderProductDto dto) {
        return productService.getProductById(dto.getId()).orElse(null);
    }
}
