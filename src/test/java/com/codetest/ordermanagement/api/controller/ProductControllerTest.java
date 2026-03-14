package com.codetest.ordermanagement.api.controller;

import com.codetest.ordermanagement.api.dto.CreateProductDto;
import com.codetest.ordermanagement.api.dto.ProductDto;
import com.codetest.ordermanagement.api.error.GlobalExceptionHandler;
import com.codetest.ordermanagement.api.mapper.ProductMapper;
import com.codetest.ordermanagement.core.domain.Product;
import com.codetest.ordermanagement.core.service.ProductService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.context.annotation.Import;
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

@WebMvcTest(ProductController.class)
@Import(GlobalExceptionHandler.class)
@WithMockUser
class ProductControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private ProductService productService;

    @MockitoBean
    private ProductMapper productMapper;

    private Product trousers;
    private Product hat;
    private ProductDto trousersDto;
    private ProductDto hatDto;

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

        trousersDto = new ProductDto(1L, "trousers", new BigDecimal("51.27"));
        hatDto = new ProductDto(2L, "hat", new BigDecimal("13.05"));
    }

    @Test
    void getAllProducts() throws Exception {
        when(productService.getAllProducts()).thenReturn(List.of(trousers, hat));
        when(productMapper.toDtoList(List.of(trousers, hat))).thenReturn(List.of(trousersDto, hatDto));

        mockMvc.perform(get("/v1/products").accept(MediaType.APPLICATION_JSON))
               .andExpect(status().isOk())
               .andExpect(content().contentType(MediaType.APPLICATION_JSON))
               .andExpect(jsonPath("$").isArray())
               .andExpect(jsonPath("$.length()").value(2))
               .andExpect(jsonPath("$[0].id").value(1))
               .andExpect(jsonPath("$[0].name").value("trousers"))
               .andExpect(jsonPath("$[0].price").value(51.27))
               .andExpect(jsonPath("$[1].id").value(2))
               .andExpect(jsonPath("$[1].name").value("hat"))
               .andExpect(jsonPath("$[1].price").value(13.05));
    }

    @Test
    void getProductByIdFound() throws Exception {
        when(productService.getProductById(1L)).thenReturn(Optional.of(trousers));
        when(productMapper.toDto(trousers)).thenReturn(trousersDto);

        mockMvc.perform(get("/v1/products/1").accept(MediaType.APPLICATION_JSON))
               .andExpect(status().isOk())
               .andExpect(content().contentType(MediaType.APPLICATION_JSON))
               .andExpect(jsonPath("$.id").value(1))
               .andExpect(jsonPath("$.name").value("trousers"))
               .andExpect(jsonPath("$.price").value(51.27));
    }

    @Test
    void getProductByIdNotFound() throws Exception {
        when(productService.getProductById(99L)).thenReturn(Optional.empty());

        mockMvc.perform(get("/v1/products/99").accept(MediaType.APPLICATION_JSON))
               .andExpect(status().isNotFound());
    }

    @Test
    void getProductByIdIsZero() throws Exception {
        mockMvc.perform(get("/v1/products/0").accept(MediaType.APPLICATION_JSON))
               .andExpect(status().isBadRequest())
               .andExpect(content().contentType(MediaType.APPLICATION_JSON))
               .andExpect(jsonPath("$.errors").isArray())
               .andExpect(jsonPath("$.errors.length()").value(1))
               .andExpect(jsonPath("$.errors", hasItem("getProductById.id: must be greater than or equal to 1")));
    }

    @Test
    void getProductByIdIsNegative() throws Exception {
        mockMvc.perform(get("/v1/products/-1").accept(MediaType.APPLICATION_JSON))
               .andExpect(status().isBadRequest())
               .andExpect(content().contentType(MediaType.APPLICATION_JSON))
               .andExpect(jsonPath("$.errors").isArray())
               .andExpect(jsonPath("$.errors.length()").value(1))
               .andExpect(jsonPath("$.errors", hasItem("getProductById.id: must be greater than or equal to 1")));
    }

    @Test
    void createProductSuccess() throws Exception {
        when(productMapper.fromCreateProductDto(any(CreateProductDto.class))).thenReturn(trousers);
        when(productService.createProduct(trousers)).thenReturn(trousers);
        when(productMapper.toDto(trousers)).thenReturn(trousersDto);

        mockMvc.perform(post("/v1/products")
                       .contentType(MediaType.APPLICATION_JSON)
                       .content("{\"name\":\"trousers\",\"price\":51.27}")
                       .with(csrf())
                       .accept(MediaType.APPLICATION_JSON))
               .andExpect(status().isCreated())
               .andExpect(content().contentType(MediaType.APPLICATION_JSON))
               .andExpect(jsonPath("$.id").value(1))
               .andExpect(jsonPath("$.name").value("trousers"))
               .andExpect(jsonPath("$.price").value(51.27));
    }

    @Test
    void createProductWithEmptyBody() throws Exception {
        mockMvc.perform(post("/v1/products")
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
    void createProductWithNullName() throws Exception {
        mockMvc.perform(post("/v1/products")
                       .contentType(MediaType.APPLICATION_JSON)
                       .content("{\"name\":null,\"price\":51.27}")
                       .with(csrf())
                       .accept(MediaType.APPLICATION_JSON))
               .andExpect(status().isBadRequest())
               .andExpect(content().contentType(MediaType.APPLICATION_JSON))
               .andExpect(jsonPath("$.errors").isArray())
               .andExpect(jsonPath("$.errors.length()").value(1))
               .andExpect(jsonPath("$.errors", hasItem("name: must not be empty")));
    }

    @Test
    void createProductWithEmptyName() throws Exception {
        mockMvc.perform(post("/v1/products")
                       .contentType(MediaType.APPLICATION_JSON)
                       .content("{\"name\":\"\",\"price\":51.27}")
                       .with(csrf())
                       .accept(MediaType.APPLICATION_JSON))
               .andExpect(status().isBadRequest())
               .andExpect(content().contentType(MediaType.APPLICATION_JSON))
               .andExpect(jsonPath("$.errors").isArray())
               .andExpect(jsonPath("$.errors.length()").value(1))
               .andExpect(jsonPath("$.errors", hasItem("name: must not be empty")));
    }

    @Test
    void createProductWithNullPrice() throws Exception {
        mockMvc.perform(post("/v1/products")
                       .contentType(MediaType.APPLICATION_JSON)
                       .content("{\"name\":\"trousers\",\"price\":null}")
                       .with(csrf())
                       .accept(MediaType.APPLICATION_JSON))
               .andExpect(status().isBadRequest())
               .andExpect(content().contentType(MediaType.APPLICATION_JSON))
               .andExpect(jsonPath("$.errors").isArray())
               .andExpect(jsonPath("$.errors.length()").value(1))
               .andExpect(jsonPath("$.errors", hasItem("price: must not be null")));
    }

    @Test
    void createProductWithInvalidPrice() throws Exception {
        mockMvc.perform(post("/v1/products")
                       .contentType(MediaType.APPLICATION_JSON)
                       .content("{\"name\":\"trousers\",\"price\":51.123}")
                       .with(csrf())
                       .accept(MediaType.APPLICATION_JSON))
               .andExpect(status().isBadRequest())
               .andExpect(content().contentType(MediaType.APPLICATION_JSON))
               .andExpect(jsonPath("$.errors").isArray())
               .andExpect(jsonPath("$.errors.length()").value(1))
               .andExpect(jsonPath("$.errors", hasItem("price: Price must have a maximum of 2 decimal places and up to 10 integer digits")));
    }
}