package com.codetest.productorders.core.domain;

import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

/**
 * Represents an order in the system. There should probably be additional fields and constraints.
 * These would be discussed and decided by the Product Owner. There should probably be a reference
 * to a customer. There should probably be a DateTime representing when the order is created.
 */
@Entity
@Table(name = "orders")
@Data
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "order_number")
    private String orderNumber;
    @Column(name = "total_price", precision = 19, scale = 2)// 64-bit NUMERIC column
    private BigDecimal totalPrice;
    @ManyToMany
    @JoinTable(
        name = "order_products",
        joinColumns = @JoinColumn(name = "order_id"),
        inverseJoinColumns = @JoinColumn(name = "product_id")
    )
    private List<Product> products;
}
