package com.codetest.productorders.core.db;

import com.codetest.productorders.core.domain.Product;
import org.springframework.data.repository.CrudRepository;

public interface ProductRepository extends CrudRepository<Product, Long> {
}