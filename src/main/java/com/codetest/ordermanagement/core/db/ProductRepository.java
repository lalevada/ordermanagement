package com.codetest.ordermanagement.core.db;

import com.codetest.ordermanagement.core.domain.Product;
import org.springframework.data.repository.CrudRepository;

public interface ProductRepository extends CrudRepository<Product, Long> {
}