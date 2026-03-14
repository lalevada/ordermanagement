package com.codetest.ordermanagement.core.service;

import com.codetest.ordermanagement.core.domain.Product;

import java.util.List;
import java.util.Optional;

public interface ProductService {

    List<Product> getAllProducts();

    Optional<Product> getProductById(Long id);

    Product createProduct(Product product);
}
