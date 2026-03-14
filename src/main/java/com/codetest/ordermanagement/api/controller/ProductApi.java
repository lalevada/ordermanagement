package com.codetest.ordermanagement.api.controller;

import com.codetest.ordermanagement.api.dto.CreateProductDto;
import com.codetest.ordermanagement.api.dto.ProductDto;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Tag(name = "Products", description = "Product management API")
@SecurityRequirement(name = "api-key")
@RequestMapping("/v1/products")
@Validated
public interface ProductApi {

    @Operation(
            summary = "Get all Products",
            description = "Gets all products.",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Success",
                            content = @Content(mediaType = "application/json", array = @ArraySchema(schema = @Schema(implementation = ProductDto.class)))),
                    @ApiResponse(responseCode = "500", description = "Server error", content = @Content)
            }
    )
    @GetMapping
    ResponseEntity<List<ProductDto>> getAllProducts();

    @Operation(
            summary = "Get Product by id",
            description = "Get a product by its id.",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Product found",
                            content = @Content(mediaType = "application/json", schema = @Schema(implementation = ProductDto.class))),
                    @ApiResponse(responseCode = "400", description = "Validation failed", content = @Content),
                    @ApiResponse(responseCode = "404", description = "Product not found", content = @Content),
                    @ApiResponse(responseCode = "500", description = "Server error", content = @Content)
            }
    )
    @GetMapping("/{id}")
    ResponseEntity<ProductDto> getProductById(
            @NotNull @Min(1L) @Parameter(name = "id", description = "The ID of the product", required = true, in = ParameterIn.PATH) @PathVariable Long id);

    @Operation(
            summary = "Create a Product",
            description = "Create a new product including price and name.",
            responses = {
                    @ApiResponse(responseCode = "201", description = "Product created",
                            content = @Content(mediaType = "application/json", schema = @Schema(implementation = ProductDto.class))),
                    @ApiResponse(responseCode = "400", description = "Validation failed", content = @Content),
                    @ApiResponse(responseCode = "500", description = "Server error", content = @Content)
            }
    )
    @PostMapping
    ResponseEntity<ProductDto> createProduct(@Valid @RequestBody CreateProductDto createProductDto);
}