package com.codetest.productorders.core.service;

import com.codetest.productorders.core.db.OrderRepository;
import com.codetest.productorders.core.domain.Order;
import com.codetest.productorders.core.domain.Product;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(SpringExtension.class)
@Import(DefaultOrderService.class)
class DefaultOrderServiceTest {

    @MockBean
    private OrderRepository orderRepository;

    @Autowired
    private DefaultOrderService defaultOrderService;

    private Product trousers;
    private Product hat;
    private Product shirt;
    private Product socks;
    private Product belt;

    @BeforeEach
    void setUp() {
        trousers = new Product();
        trousers.setId(1L);
        trousers.setName("trousers");
        trousers.setPrice(new BigDecimal("51.27"));

        hat = new Product();
        hat.setId(2L);
        hat.setName("hat");
        hat.setPrice(new BigDecimal("13.05"));

        shirt = new Product();
        shirt.setId(3L);
        shirt.setName("shirt");
        shirt.setPrice(new BigDecimal("22.00"));

        socks = new Product();
        socks.setId(4L);
        socks.setName("socks");
        socks.setPrice(new BigDecimal("5.99"));

        belt = new Product();
        belt.setId(5L);
        belt.setName("belt");
        belt.setPrice(new BigDecimal("18.50"));
    }

    @Test
    void createOrder() {
        Order order = new Order();
        order.setOrderNumber("ORD-001");
        order.setProducts(List.of(trousers, hat, hat, shirt, socks, belt, belt));

        when(orderRepository.save(order)).thenReturn(order);

        Order result = defaultOrderService.createOrder(order);

        verify(orderRepository).save(order);
        assertThat(result).isEqualTo(order);
        assertThat(result.getProducts()).hasSize(7);
        assertThat(result.getTotalPrice()).isNull();
    }

    @Test
    void getAllOrders() {
        Order order1 = new Order();
        order1.setId(1L);
        order1.setOrderNumber("ORD-001");
        order1.setProducts(List.of(trousers));

        Order order2 = new Order();
        order2.setId(2L);
        order2.setOrderNumber("ORD-002");
        order2.setProducts(List.of(hat));

        when(orderRepository.findAll()).thenReturn(List.of(order1, order2));

        Iterable<Order> result = defaultOrderService.getAllOrders();

        verify(orderRepository).findAll();

        List<Order> orders = (List<Order>) result;
        assertThat(orders).hasSize(2);

        Product order1Product = orders.getFirst().getProducts().getFirst();
        assertThat(order1Product.getId()).isEqualTo(1L);
        assertThat(order1Product.getName()).isEqualTo("trousers");
        assertThat(order1Product.getPrice()).isEqualByComparingTo("51.27");

        Product order2Product = orders.get(1).getProducts().getFirst();
        assertThat(order2Product.getId()).isEqualTo(2L);
        assertThat(order2Product.getName()).isEqualTo("hat");
        assertThat(order2Product.getPrice()).isEqualByComparingTo("13.05");
    }

    @Test
    void getOrderById() {
        Order order = new Order();
        order.setId(1L);
        order.setOrderNumber("ORD-001");
        order.setProducts(List.of(trousers, hat));

        when(orderRepository.findById(1L)).thenReturn(Optional.of(order));

        Optional<Order> result = defaultOrderService.getOrderById(1L);

        verify(orderRepository).findById(1L);
        assertThat(result).isPresent();
        assertThat(result.get().getOrderNumber()).isEqualTo("ORD-001");

        List<Product> products = result.get().getProducts();
        assertThat(products).hasSize(2);
        assertThat(products.getFirst().getId()).isEqualTo(1L);
        assertThat(products.getFirst().getName()).isEqualTo("trousers");
        assertThat(products.getFirst().getPrice()).isEqualByComparingTo("51.27");
        assertThat(products.get(1).getId()).isEqualTo(2L);
        assertThat(products.get(1).getName()).isEqualTo("hat");
        assertThat(products.get(1).getPrice()).isEqualByComparingTo("13.05");
    }

    @Test
    void getOrderByIdNotFound() {
        when(orderRepository.findById(99L)).thenReturn(Optional.empty());

        Optional<Order> result = defaultOrderService.getOrderById(99L);

        verify(orderRepository).findById(99L);
        assertThat(result).isEmpty();
    }
}