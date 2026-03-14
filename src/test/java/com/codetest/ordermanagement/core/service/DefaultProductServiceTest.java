package com.codetest.ordermanagement.core.service;

import com.codetest.ordermanagement.core.db.ProductRepository;
import com.codetest.ordermanagement.core.domain.Product;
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
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(SpringExtension.class)
@Import(DefaultProductService.class)
class DefaultProductServiceTest {

    @MockitoBean
    private ProductRepository productRepository;

    @Autowired
    private DefaultProductService defaultProductService;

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
    void createProduct() {
        Product jacket = new Product();
        jacket.setName("jacket");
        jacket.setPrice(new BigDecimal("71.36"));

        Product saved = new Product();
        saved.setId(3L);
        saved.setName("jacket");
        saved.setPrice(new BigDecimal("71.36"));

        when(productRepository.save(jacket)).thenReturn(saved);

        Product result = defaultProductService.createProduct(jacket);

        verify(productRepository).save(jacket);
        assertThat(result.getId()).isEqualTo(3L);
        assertThat(result.getName()).isEqualTo("jacket");
        assertThat(result.getPrice()).isEqualByComparingTo("71.36");
    }

    @Test
    void getAllProducts() {
        when(productRepository.findAll()).thenReturn(List.of(trousers, hat));

        List<Product> result = defaultProductService.getAllProducts();

        verify(productRepository).findAll();
        assertThat(result).hasSize(2);
        assertThat(result.getFirst().getId()).isEqualTo(1L);
        assertThat(result.getFirst().getName()).isEqualTo("trousers");
        assertThat(result.getFirst().getPrice()).isEqualByComparingTo("51.27");
        assertThat(result.get(1).getId()).isEqualTo(2L);
        assertThat(result.get(1).getName()).isEqualTo("hat");
        assertThat(result.get(1).getPrice()).isEqualByComparingTo("13.05");
    }

    @Test
    void getProductById() {
        when(productRepository.findById(1L)).thenReturn(Optional.of(trousers));

        Optional<Product> result = defaultProductService.getProductById(1L);

        verify(productRepository).findById(1L);
        assertThat(result).isPresent();
        assertThat(result.get().getId()).isEqualTo(1L);
        assertThat(result.get().getName()).isEqualTo("trousers");
        assertThat(result.get().getPrice()).isEqualByComparingTo("51.27");
    }

    @Test
    void getProductByIdNotFound() {
        when(productRepository.findById(99L)).thenReturn(Optional.empty());

        Optional<Product> result = defaultProductService.getProductById(99L);

        verify(productRepository).findById(99L);
        assertThat(result).isEmpty();
    }
}
