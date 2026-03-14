package com.codetest.ordermanagement.api.mapper;

import com.codetest.ordermanagement.api.dto.CreateOrderDto;
import com.codetest.ordermanagement.api.dto.CreateOrderProductDto;
import com.codetest.ordermanagement.api.dto.OrderDto;
import com.codetest.ordermanagement.core.domain.Order;
import com.codetest.ordermanagement.core.domain.Product;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import com.codetest.ordermanagement.core.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;

@ExtendWith(SpringExtension.class)
@Import({OrderMapperImpl.class, ProductMapperImpl.class})
class OrderMapperTest {

    @Autowired
    private OrderMapper orderMapper;

    @MockitoBean
    private ProductService productService;

    private Product trousers;
    private Product hat;
    private Order order;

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

        order = new Order();
        order.setId(1L);
        order.setOrderNumber("ORD-001");
        order.setTotalPrice(new BigDecimal("64.32"));
        order.setProducts(List.of(trousers, hat));
    }

    @Test
    void fromDto() {
        when(productService.getProductById(1L)).thenReturn(Optional.of(trousers));
        when(productService.getProductById(2L)).thenReturn(Optional.of(hat));

        CreateOrderDto dto = new CreateOrderDto("ORD-001", List.of(
                new CreateOrderProductDto(1L),
                new CreateOrderProductDto(2L)));

        Order result = orderMapper.fromDto(dto);

        assertThat(result.getOrderNumber()).isEqualTo("ORD-001");
        assertThat(result.getProducts()).hasSize(2);
        assertThat(result.getProducts().getFirst().getId()).isEqualTo(1L);
        assertThat(result.getProducts().getFirst().getName()).isEqualTo("trousers");
        assertThat(result.getProducts().get(1).getId()).isEqualTo(2L);
        assertThat(result.getProducts().get(1).getName()).isEqualTo("hat");
    }

    @Test
    void fromDtoWithNullDto() {
        Order result = orderMapper.fromDto(null);

        assertThat(result).isNull();
    }

    @Test
    void toDto() {
        OrderDto result = orderMapper.toDto(order);

        assertThat(result.getId()).isEqualTo(1L);
        assertThat(result.getOrderNumber()).isEqualTo("ORD-001");
        assertThat(result.getTotalPrice()).isEqualByComparingTo("64.32");
        assertThat(result.getProducts()).hasSize(2);
        assertThat(result.getProducts().getFirst().getId()).isEqualTo(1L);
        assertThat(result.getProducts().getFirst().getName()).isEqualTo("trousers");
        assertThat(result.getProducts().getFirst().getPrice()).isEqualByComparingTo("51.27");
        assertThat(result.getProducts().get(1).getId()).isEqualTo(2L);
        assertThat(result.getProducts().get(1).getName()).isEqualTo("hat");
        assertThat(result.getProducts().get(1).getPrice()).isEqualByComparingTo("13.05");
    }

    @Test
    void toDtoWithNullOrder() {
        OrderDto result = orderMapper.toDto(null);

        assertThat(result).isNull();
    }

    @Test
    void toDtoList() {
        Order order2 = new Order();
        order2.setId(2L);
        order2.setOrderNumber("ORD-002");
        order2.setTotalPrice(new BigDecimal("13.05"));
        order2.setProducts(List.of(hat));

        List<OrderDto> result = orderMapper.toDtoList(List.of(order, order2));

        assertThat(result).hasSize(2);
        assertThat(result.getFirst().getId()).isEqualTo(1L);
        assertThat(result.getFirst().getOrderNumber()).isEqualTo("ORD-001");
        assertThat(result.getFirst().getTotalPrice()).isEqualByComparingTo("64.32");
        assertThat(result.getFirst().getProducts()).hasSize(2);
        assertThat(result.get(1).getId()).isEqualTo(2L);
        assertThat(result.get(1).getOrderNumber()).isEqualTo("ORD-002");
        assertThat(result.get(1).getTotalPrice()).isEqualByComparingTo("13.05");
        assertThat(result.get(1).getProducts()).hasSize(1);
    }

    @Test
    void toDtoListWithEmptyList() {
        List<OrderDto> result = orderMapper.toDtoList(List.of());

        assertThat(result).isEmpty();
    }

    @Test
    void toDtoListWithNullList() {
        List<OrderDto> result = orderMapper.toDtoList(null);

        assertThat(result).isNull();
    }
}