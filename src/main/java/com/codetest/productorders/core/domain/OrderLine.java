package com.codetest.productorders.core.domain;

import jakarta.persistence.*;
import lombok.Data;

/**
 * This class is necessary to allow a quantity of a certain product to be ordered.
 * This class would be created in consultation with the Product Owner.
 */
@Entity
@Table(name = "order_lines")
@Data
public class OrderLine {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne
    @JoinColumn(name = "order_id")
    private Order order;
    @ManyToOne
    @JoinColumn(name = "product_id")
    private Product product;
    private Integer quantity;
}
