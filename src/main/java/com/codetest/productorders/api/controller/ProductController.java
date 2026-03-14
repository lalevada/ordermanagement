package com.codetest.productorders.api.controller;

import com.codetest.productorders.api.dto.ProductDto;
import com.codetest.productorders.api.mapper.ProductMapper;
import com.codetest.productorders.core.service.ProductService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class ProductController implements ProductApi {

    private final ProductMapper productMapper;
    private final ProductService productService;

    public ProductController(ProductService productService, ProductMapper productMapper) {
        this.productService = productService;
        this.productMapper = productMapper;
    }

    @Override
    public ResponseEntity<List<ProductDto>> getAllProducts() {
        return ResponseEntity.ok(productMapper.toDtoList(productService.getAllProducts()));
    }

    @Override
    public ResponseEntity<ProductDto> getProductById(@PathVariable Long id) {
        return productService.getProductById(id)
                             .map(product -> ResponseEntity.ok(productMapper.toDto(product)))
                             .orElse(ResponseEntity.notFound().build());
    }
}