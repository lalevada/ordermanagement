package com.codetest.productorders.core.db;

import com.codetest.productorders.core.domain.Order;
import com.codetest.productorders.core.domain.Product;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class OrderRepositoryTest {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private ProductRepository productRepository;

    private Product trousers;
    private Product hat;

    @BeforeEach
    void setUp() {
        Product trousers = new Product();
        trousers.setName("trousers");
        trousers.setPrice(new BigDecimal("51.27"));
        this.trousers = productRepository.save(trousers);

        Product hat = new Product();
        hat.setName("hat");
        hat.setPrice(new BigDecimal("13.05"));
        this.hat = productRepository.save(hat);
    }

    @Test
    void addOrderWithFiveProducts() {
        Product shirt = new Product();
        shirt.setName("shirt");
        shirt.setPrice(new BigDecimal("22.00"));
        shirt = productRepository.save(shirt);

        Product socks = new Product();
        socks.setName("socks");
        socks.setPrice(new BigDecimal("5.99"));
        socks = productRepository.save(socks);

        Product belt = new Product();
        belt.setName("belt");
        belt.setPrice(new BigDecimal("18.50"));
        belt = productRepository.save(belt);

        Order order = new Order();
        order.setOrderNumber("ORD-001");
        order.setProducts(List.of(trousers, hat, hat, shirt, socks, belt, belt));
        order.setTotalPrice(new BigDecimal("142.36"));

        Order saved = orderRepository.save(order);

        assertThat(saved.getId()).isNotNull();
        assertThat(saved.getProducts()).hasSize(7);
        assertThat(saved.getTotalPrice()).isEqualByComparingTo("142.36");
    }

    @Test
    void getAllOrders() {
        Order order1 = new Order();
        order1.setOrderNumber("ORD-001");
        order1.setProducts(List.of(trousers));
        order1.setTotalPrice(new BigDecimal("51.27"));
        orderRepository.save(order1);

        Order order2 = new Order();
        order2.setOrderNumber("ORD-002");
        order2.setProducts(List.of(hat));
        order2.setTotalPrice(new BigDecimal("13.05"));
        orderRepository.save(order2);

        Iterable<Order> orders = orderRepository.findAll();

        assertThat(orders).hasSize(2);
    }

    @Test
    void getOrderById() {
        Order order = new Order();
        order.setOrderNumber("ORD-001");
        order.setProducts(List.of(trousers, hat));
        order.setTotalPrice(new BigDecimal("64.32"));
        Order saved = orderRepository.save(order);

        Optional<Order> found = orderRepository.findById(saved.getId());

        assertThat(found).isPresent();
        assertThat(found.get().getOrderNumber()).isEqualTo("ORD-001");
        assertThat(found.get().getTotalPrice()).isEqualByComparingTo("64.32");

        List<Product> products = found.get().getProducts();
        assertThat(products).hasSize(2);
        assertThat(products.getFirst().getId()).isEqualTo(trousers.getId());
        assertThat(products.get(0).getName()).isEqualTo("trousers");
        assertThat(products.get(0).getPrice()).isEqualByComparingTo("51.27");
        assertThat(products.get(1).getId()).isEqualTo(hat.getId());
        assertThat(products.get(1).getName()).isEqualTo("hat");
        assertThat(products.get(1).getPrice()).isEqualByComparingTo("13.05");
    }

    @Test
    void getOrderByIdNotFound() {
        Order order = new Order();
        order.setOrderNumber("ORD-001");
        order.setProducts(List.of(trousers, hat));
        order.setTotalPrice(new BigDecimal("64.32"));
        orderRepository.save(order);

        Optional<Order> found = orderRepository.findById(Long.MAX_VALUE);

        assertThat(found).isEmpty();
    }
}