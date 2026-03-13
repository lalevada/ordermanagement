package com.codetest.productorders.core.db;

import com.codetest.productorders.core.domain.Order;
import org.springframework.data.repository.CrudRepository;

public interface OrderRepository extends CrudRepository<Order, Long> {
}