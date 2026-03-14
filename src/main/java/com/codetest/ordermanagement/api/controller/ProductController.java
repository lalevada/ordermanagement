package com.codetest.ordermanagement.api.controller;

import com.codetest.ordermanagement.api.dto.CreateProductDto;
import com.codetest.ordermanagement.api.dto.ProductDto;
import com.codetest.ordermanagement.api.mapper.ProductMapper;
import com.codetest.ordermanagement.core.service.ProductService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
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

    @Override
    public ResponseEntity<ProductDto> createProduct(@RequestBody CreateProductDto createProductDto) {
        var savedProduct = productService.createProduct(productMapper.fromCreateProductDto(createProductDto));

        return ResponseEntity.status(HttpStatus.CREATED).body(productMapper.toDto(savedProduct));
    }
}