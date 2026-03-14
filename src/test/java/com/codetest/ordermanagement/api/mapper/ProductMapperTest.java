package com.codetest.ordermanagement.api.mapper;

import com.codetest.ordermanagement.api.dto.CreateOrderProductDto;
import com.codetest.ordermanagement.api.dto.CreateProductDto;
import com.codetest.ordermanagement.api.dto.ProductDto;
import com.codetest.ordermanagement.core.db.ProductRepository;
import com.codetest.ordermanagement.core.domain.Product;
import com.codetest.ordermanagement.core.service.DefaultProductService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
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
@Import({ProductMapperImpl.class, DefaultProductService.class})
class ProductMapperTest {

    @Autowired
    private ProductMapper productMapper;

    @MockitoBean
    private ProductRepository productRepository;

    private Product trousers;
    private Product hat;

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
    }

    @Test
    void fromCreateProductDtoTest() {
        CreateProductDto dto = new CreateProductDto("trousers", new BigDecimal("51.27"));

        Product result = productMapper.fromCreateProductDto(dto);

        assertThat(result.getName()).isEqualTo("trousers");
        assertThat(result.getPrice()).isEqualByComparingTo("51.27");
    }

    @Test
    void fromCreateProductDtoToListTest() {
        List<CreateProductDto> dtos = List.of(
                new CreateProductDto("trousers", new BigDecimal("51.27")),
                new CreateProductDto("hat", new BigDecimal("13.05")));

        List<Product> result = productMapper.fromCreateProductDtoToList(dtos);

        assertThat(result).hasSize(2);
        assertThat(result.getFirst().getName()).isEqualTo("trousers");
        assertThat(result.getFirst().getPrice()).isEqualByComparingTo("51.27");
        assertThat(result.get(1).getName()).isEqualTo("hat");
        assertThat(result.get(1).getPrice()).isEqualByComparingTo("13.05");
    }

    @Test
    void fromCreateOrderDtoTest() {
        when(productRepository.findById(1L)).thenReturn(Optional.of(trousers));

        Product result = productMapper.fromCreateOrderDto(new CreateOrderProductDto(1L));

        assertThat(result.getId()).isEqualTo(1L);
        assertThat(result.getName()).isEqualTo("trousers");
        assertThat(result.getPrice()).isEqualByComparingTo("51.27");
    }

    @Test
    void fromCreateOrderDtoListTest() {
        when(productRepository.findById(1L)).thenReturn(Optional.of(trousers));
        when(productRepository.findById(2L)).thenReturn(Optional.of(hat));

        List<Product> result = productMapper.fromCreateOrderDtoList(List.of(
                new CreateOrderProductDto(1L),
                new CreateOrderProductDto(2L)));

        assertThat(result).hasSize(2);
        assertThat(result.getFirst().getId()).isEqualTo(1L);
        assertThat(result.getFirst().getName()).isEqualTo("trousers");
        assertThat(result.getFirst().getPrice()).isEqualByComparingTo("51.27");
        assertThat(result.get(1).getId()).isEqualTo(2L);
        assertThat(result.get(1).getName()).isEqualTo("hat");
        assertThat(result.get(1).getPrice()).isEqualByComparingTo("13.05");
    }

    @Test
    void toDtoTest() {
        ProductDto result = productMapper.toDto(trousers);

        assertThat(result.getId()).isEqualTo(1L);
        assertThat(result.getName()).isEqualTo("trousers");
        assertThat(result.getPrice()).isEqualByComparingTo("51.27");
    }

    @Test
    void toDtoWithNullProductTest() {
        ProductDto result = productMapper.toDto(null);

        assertThat(result).isNull();
    }

    @Test
    void toDtoListTest() {
        List<ProductDto> result = productMapper.toDtoList(List.of(trousers, hat));

        assertThat(result).hasSize(2);
        assertThat(result.getFirst().getId()).isEqualTo(1L);
        assertThat(result.getFirst().getName()).isEqualTo("trousers");
        assertThat(result.getFirst().getPrice()).isEqualByComparingTo("51.27");
        assertThat(result.get(1).getId()).isEqualTo(2L);
        assertThat(result.get(1).getName()).isEqualTo("hat");
        assertThat(result.get(1).getPrice()).isEqualByComparingTo("13.05");
    }

    @Test
    void toDtoListWithEmptyListTest() {
        List<ProductDto> result = productMapper.toDtoList(List.of());

        assertThat(result).isEmpty();
    }

    @Test
    void toDtoListWithNullListTest() {
        List<ProductDto> result = productMapper.toDtoList(null);

        assertThat(result).isNull();
    }
}