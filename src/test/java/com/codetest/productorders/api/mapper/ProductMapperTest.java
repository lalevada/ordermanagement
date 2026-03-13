package com.codetest.productorders.api.mapper;

import com.codetest.productorders.api.dto.ProductDto;
import com.codetest.productorders.core.domain.Product;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import java.math.BigDecimal;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@ExtendWith(SpringExtension.class)
@Import(ProductMapperImpl.class)
class ProductMapperTest {

    @Autowired
    private ProductMapper productMapper;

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
    void toDto() {
        ProductDto result = productMapper.toDto(trousers);

        assertThat(result.getId()).isEqualTo(1L);
        assertThat(result.getName()).isEqualTo("trousers");
        assertThat(result.getPrice()).isEqualByComparingTo("51.27");
    }

    @Test
    void toDtoWithNullProduct() {
        ProductDto result = productMapper.toDto(null);

        assertThat(result).isNull();
    }

    @Test
    void toDtoList() {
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
    void toDtoListWithEmptyList() {
        List<ProductDto> result = productMapper.toDtoList(List.of());

        assertThat(result).isEmpty();
    }

    @Test
    void toDtoListWithNullList() {
        List<ProductDto> result = productMapper.toDtoList(null);

        assertThat(result).isNull();
    }
}