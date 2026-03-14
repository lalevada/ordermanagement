package com.codetest.ordermanagement.core.service;

import com.codetest.ordermanagement.core.db.OrderRepository;
import com.codetest.ordermanagement.core.domain.Order;
import com.codetest.ordermanagement.core.domain.Product;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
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

    @MockitoBean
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
        order1.setProducts(List.of(trousers, hat));

        Order order2 = new Order();
        order2.setId(2L);
        order2.setOrderNumber("ORD-002");
        order2.setProducts(List.of(hat, shirt));

        when(orderRepository.findAll()).thenReturn(List.of(order1, order2));

        List<Order> orders = defaultOrderService.getAllOrders();

        verify(orderRepository).findAll();

        assertThat(orders).hasSize(2);

        Order resultOrder1 = orders.getFirst();
        assertThat(resultOrder1.getTotalPrice()).isEqualByComparingTo("64.32");
        List<Product> order1Products = resultOrder1.getProducts();
        assertThat(order1Products.getFirst().getId()).isEqualTo(1L);
        assertThat(order1Products.get(0).getName()).isEqualTo("trousers");
        assertThat(order1Products.get(0).getPrice()).isEqualByComparingTo("51.27");
        assertThat(order1Products.get(1).getId()).isEqualTo(2L);
        assertThat(order1Products.get(1).getName()).isEqualTo("hat");
        assertThat(order1Products.get(1).getPrice()).isEqualByComparingTo("13.05");

        Order resultOrder2 = orders.get(1);
        assertThat(resultOrder2.getTotalPrice()).isEqualByComparingTo("35.05");
        List<Product> order2Products = resultOrder2.getProducts();
        assertThat(order2Products.getFirst().getId()).isEqualTo(2L);
        assertThat(order2Products.get(0).getName()).isEqualTo("hat");
        assertThat(order2Products.get(0).getPrice()).isEqualByComparingTo("13.05");
        assertThat(order2Products.get(1).getId()).isEqualTo(3L);
        assertThat(order2Products.get(1).getName()).isEqualTo("shirt");
        assertThat(order2Products.get(1).getPrice()).isEqualByComparingTo("22.00");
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
        assertThat(result.get().getTotalPrice()).isEqualTo(new BigDecimal("64.32"));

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

    @Test
    void calculateTotalPriceWithMultipleProducts() {
        Order order = new Order();
        order.setProducts(List.of(trousers, hat, shirt));

        Order result = defaultOrderService.calculateTotalPrice(order);

        assertThat(result.getTotalPrice()).isEqualByComparingTo("86.32");
    }

    @Test
    void calculateTotalPriceWithSingleProduct() {
        Order order = new Order();
        order.setProducts(List.of(trousers));

        Order result = defaultOrderService.calculateTotalPrice(order);

        assertThat(result.getTotalPrice()).isEqualByComparingTo("51.27");
    }

    @Test
    void calculateTotalPriceWithEmptyProductsList() {
        Order order = new Order();
        order.setProducts(List.of());

        Order result = defaultOrderService.calculateTotalPrice(order);

        assertThat(result.getTotalPrice()).isEqualByComparingTo(BigDecimal.ZERO);
    }

    @Test
    void calculateTotalPriceWithDuplicateProducts() {
        Order order = new Order();
        order.setProducts(List.of(hat, hat, hat));

        Order result = defaultOrderService.calculateTotalPrice(order);

        assertThat(result.getTotalPrice()).isEqualByComparingTo("39.15");
    }

    @Test
    void calculateTotalPriceWithOneNullProductPrice() {
        Product freebie = new Product();
        freebie.setId(6L);
        freebie.setName("freebie");

        Order order = new Order();
        order.setProducts(List.of(trousers, freebie));

        Order result = defaultOrderService.calculateTotalPrice(order);

        assertThat(result.getTotalPrice()).isEqualByComparingTo("51.27");
    }

    @Test
    void calculateTotalPriceWithAllNullProductPrices() {
        Product freebie1 = new Product();
        freebie1.setId(6L);
        Product freebie2 = new Product();
        freebie2.setId(7L);

        Order order = new Order();
        order.setProducts(List.of(freebie1, freebie2));

        Order result = defaultOrderService.calculateTotalPrice(order);

        assertThat(result.getTotalPrice()).isEqualByComparingTo(BigDecimal.ZERO);
    }

    @Test
    void calculateTotalPriceWithNullOrder() {
        Order result = defaultOrderService.calculateTotalPrice(null);

        assertThat(result).isNull();
    }
}