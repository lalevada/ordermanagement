package com.codetest.ordermanagement.core.domain;

import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;

/**
 * Represents a product in the system. There should probably be additional fields and constraints.
 * These would be discussed and decided by the Product Owner. There should probably be a SKU identifier.
 */
@Entity
@Table(name = "products")
@Data
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    @Column(precision = 19, scale = 2, nullable = false)// 64-bit NUMERIC column
    private BigDecimal price;
}
