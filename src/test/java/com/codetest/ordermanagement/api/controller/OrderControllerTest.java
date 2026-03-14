package com.codetest.ordermanagement.api.controller;

import com.codetest.ordermanagement.api.dto.CreateOrderDto;
import com.codetest.ordermanagement.api.dto.OrderDto;
import com.codetest.ordermanagement.api.mapper.OrderMapper;
import com.codetest.ordermanagement.core.domain.Order;
import com.codetest.ordermanagement.core.domain.Product;
import com.codetest.ordermanagement.core.service.OrderService;
import com.codetest.ordermanagement.core.service.ProductService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.hamcrest.Matchers.hasItem;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(OrderController.class)
@WithMockUser
class OrderControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private OrderService orderService;

    @MockitoBean
    private ProductService productService;

    @MockitoBean
    private OrderMapper orderMapper;

    private Order order;
    private OrderDto orderDto;
    private Optional<Product> trousersOpt;

    @BeforeEach
    void setUp() {
        Product trousers = new Product();
        trousers.setId(1L);
        trousers.setName("trousers");
        trousers.setPrice(new BigDecimal("51.27"));

        trousersOpt = Optional.of(trousers);

        Product hat = new Product();
        hat.setId(2L);
        hat.setName("hat");
        hat.setPrice(new BigDecimal("13.05"));

        order = new Order();
        order.setId(1L);
        order.setOrderNumber("ORD-001");
        order.setTotalPrice(new BigDecimal("64.32"));
        order.setProducts(List.of(trousers, hat));

        orderDto = new OrderDto(1L, "ORD-001", new BigDecimal("64.32"), List.of(trousers, hat));
    }

    @Test
    void createOrderSuccess() throws Exception {
        when(orderMapper.fromDto(any(CreateOrderDto.class))).thenReturn(order);
        when(orderService.createOrder(order)).thenReturn(order);
        when(orderMapper.toDto(order)).thenReturn(orderDto);
        when(productService.getProductById(any())).thenReturn(trousersOpt);

        mockMvc.perform(post("/v1/orders")
                       .contentType(MediaType.APPLICATION_JSON)
                       .content("{\"orderNumber\":\"ORD-001\",\"products\":[{\"id\":1},{\"id\":2}]}")
                       .with(csrf())
                       .accept(MediaType.APPLICATION_JSON))
               .andExpect(status().isCreated())
               .andExpect(content().contentType(MediaType.APPLICATION_JSON))
               .andExpect(jsonPath("$.id").value(1))
               .andExpect(jsonPath("$.orderNumber").value("ORD-001"))
               .andExpect(jsonPath("$.totalPrice").value(64.32));
    }

    @Test
    void createOrderWithEmptyBody() throws Exception {
        mockMvc.perform(post("/v1/orders")
                       .contentType(MediaType.APPLICATION_JSON)
                       .with(csrf())
                       .accept(MediaType.APPLICATION_JSON))
               .andExpect(status().isBadRequest())
               .andExpect(content().contentType(MediaType.APPLICATION_JSON))
               .andExpect(jsonPath("$.errors").isArray())
               .andExpect(jsonPath("$.errors.length()").value(1))
               .andExpect(jsonPath("$.errors", hasItem("Request body is missing or malformed")));
    }

    @Test
    void createOrderWithProductNullId() throws Exception {
        mockMvc.perform(post("/v1/orders")
                       .contentType(MediaType.APPLICATION_JSON)
                       .content("{\"orderNumber\":\"ORD-001\",\"products\":[{\"id\":null}]}")
                       .with(csrf())
                       .accept(MediaType.APPLICATION_JSON))
               .andExpect(status().isBadRequest())
               .andExpect(content().contentType(MediaType.APPLICATION_JSON))
               .andExpect(jsonPath("$.errors").isArray())
               .andExpect(jsonPath("$.errors.length()").value(1))
               .andExpect(jsonPath("$.errors", hasItem("products[0].id: must not be null")));
    }

    @Test
    void createOrderWithNullOrderNumber() throws Exception {
        when(productService.getProductById(any())).thenReturn(trousersOpt);

        mockMvc.perform(post("/v1/orders")
                       .contentType(MediaType.APPLICATION_JSON)
                       .content("{\"orderNumber\":null,\"products\":[{\"id\":1}]}")
                       .with(csrf())
                       .accept(MediaType.APPLICATION_JSON))
               .andExpect(status().isBadRequest())
               .andExpect(content().contentType(MediaType.APPLICATION_JSON))
               .andExpect(jsonPath("$.errors").isArray())
               .andExpect(jsonPath("$.errors.length()").value(1))
               .andExpect(jsonPath("$.errors", hasItem("orderNumber: must not be null")));
    }

    @Test
    void getAllOrders() throws Exception {
        Order order2 = new Order();
        order2.setId(2L);
        order2.setOrderNumber("ORD-002");
        order2.setTotalPrice(new BigDecimal("13.05"));

        OrderDto orderDto2 = new OrderDto(2L, "ORD-002", new BigDecimal("13.05"), List.of());

        when(orderService.getAllOrders()).thenReturn(List.of(order, order2));
        when(orderMapper.toDtoList(List.of(order, order2))).thenReturn(List.of(orderDto, orderDto2));

        mockMvc.perform(get("/v1/orders").accept(MediaType.APPLICATION_JSON))
               .andExpect(status().isOk())
               .andExpect(content().contentType(MediaType.APPLICATION_JSON))
               .andExpect(jsonPath("$").isArray())
               .andExpect(jsonPath("$.length()").value(2))
               .andExpect(jsonPath("$[0].id").value(1))
               .andExpect(jsonPath("$[0].orderNumber").value("ORD-001"))
               .andExpect(jsonPath("$[0].totalPrice").value(64.32))
               .andExpect(jsonPath("$[1].id").value(2))
               .andExpect(jsonPath("$[1].orderNumber").value("ORD-002"))
               .andExpect(jsonPath("$[1].totalPrice").value(13.05));
    }

    @Test
    void getOrderFound() throws Exception {
        when(orderService.getOrderById(1L)).thenReturn(Optional.of(order));
        when(orderMapper.toDto(order)).thenReturn(orderDto);

        mockMvc.perform(get("/v1/orders/1").accept(MediaType.APPLICATION_JSON))
               .andExpect(status().isOk())
               .andExpect(content().contentType(MediaType.APPLICATION_JSON))
               .andExpect(jsonPath("$.id").value(1))
               .andExpect(jsonPath("$.orderNumber").value("ORD-001"))
               .andExpect(jsonPath("$.totalPrice").value(64.32))
               .andExpect(jsonPath("$.products").isArray())
               .andExpect(jsonPath("$.products.length()").value(2));
    }

    @Test
    void getOrderNotFound() throws Exception {
        when(orderService.getOrderById(99L)).thenReturn(Optional.empty());

        mockMvc.perform(get("/v1/orders/99").accept(MediaType.APPLICATION_JSON))
               .andExpect(status().isNotFound());
    }

    @Test
    void getOrderIdIsZero() throws Exception {
         mockMvc.perform(get("/v1/orders/0").accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isBadRequest())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.errors").isArray())
                .andExpect(jsonPath("$.errors.length()").value(1))
                .andExpect(jsonPath("$.errors", hasItem("getOrder.id: must be greater than or equal to 1")));
    }

    @Test
    void getOrderIdIsNegative() throws Exception {
        mockMvc.perform(get("/v1/orders/-1").accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isBadRequest())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.errors").isArray())
                .andExpect(jsonPath("$.errors.length()").value(1))
                .andExpect(jsonPath("$.errors", hasItem("getOrder.id: must be greater than or equal to 1")));
    }
}