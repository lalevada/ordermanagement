package com.codetest.ordermanagement.api.controller;

import com.codetest.ordermanagement.api.dto.CreateOrderDto;
import com.codetest.ordermanagement.api.dto.OrderDto;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Tag(name = "Orders", description = "Order management API")
@SecurityRequirement(name = "api-key")
@RequestMapping("/v1/orders")
@Validated
public interface OrderApi {

    @Operation(
            summary = "Get all Orders",
            description = "Gets all orders and their Products.",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Orders found",
                            content = @Content(mediaType = "application/json", array = @ArraySchema(schema = @Schema(implementation = OrderDto.class)))),
                    @ApiResponse(responseCode = "500", description = "Server error", content = @Content)
            }
    )
    @GetMapping
    ResponseEntity<List<OrderDto>> getAllOrders();

    @Operation(
            summary = "Get Order by id",
            description = "Get an order and its Products by the order id.",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Order found",
                            content = @Content(mediaType = "application/json", schema = @Schema(implementation = OrderDto.class))),
                    @ApiResponse(responseCode = "400", description = "Validation failed", content = @Content),
                    @ApiResponse(responseCode = "404", description = "Order not found", content = @Content),
                    @ApiResponse(responseCode = "500", description = "Server error", content = @Content)
            }
    )
    @GetMapping("/{id}")
    ResponseEntity<OrderDto> getOrder(
            @NotNull @Min(1L) @Parameter(name = "id", description = "The ID of the order", required = true, in = ParameterIn.PATH) @PathVariable Long id);

    @Operation(
            summary = "Create an Order",
            description = "Create a new order with a list of products.",
            responses = {
                    @ApiResponse(responseCode = "201", description = "Order created",
                            content = @Content(mediaType = "application/json", schema = @Schema(implementation = OrderDto.class))),
                    @ApiResponse(responseCode = "400", description = "Validation failed", content = @Content),
                    @ApiResponse(responseCode = "500", description = "Server error", content = @Content)
            }
    )
    @PostMapping
    ResponseEntity<OrderDto> createOrder(@Valid @RequestBody CreateOrderDto createOrderDto);
}