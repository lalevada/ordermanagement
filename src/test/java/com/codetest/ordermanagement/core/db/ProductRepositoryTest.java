package com.codetest.ordermanagement.core.db;

import com.codetest.ordermanagement.core.domain.Product;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.math.BigDecimal;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class ProductRepositoryTest {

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
    void addProduct() {
        Product jacket = new Product();
        jacket.setName("jacket");
        jacket.setPrice(new BigDecimal("71.36"));

        Product saved = productRepository.save(jacket);

        assertThat(saved.getId()).isNotNull();
        assertThat(saved.getName()).isEqualTo("jacket");
        assertThat(saved.getPrice()).isEqualByComparingTo("71.36");

        Iterable<Product> products = productRepository.findAll();

        assertThat(products).hasSize(3);
    }

    @Test
    void getAllProducts() {
        Iterable<Product> products = productRepository.findAll();

        assertThat(products).hasSize(2);
    }

    @Test
    void getProductById() {
        Optional<Product> found = productRepository.findById(trousers.getId());

        assertThat(found).isPresent();
        assertThat(found.get().getName()).isEqualTo("trousers");
        assertThat(found.get().getPrice()).isEqualByComparingTo("51.27");
    }
}