package com.codetest.ordermanagement.core.db;

import com.codetest.ordermanagement.core.domain.Order;
import org.springframework.data.repository.CrudRepository;

public interface OrderRepository extends CrudRepository<Order, Long> {
}