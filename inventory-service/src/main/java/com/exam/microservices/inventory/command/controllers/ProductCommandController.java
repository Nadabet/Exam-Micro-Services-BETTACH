package com.exam.microservices.inventory.command.controllers;

import com.exam.microservices.inventory.command.commands.CreateProductCommand;
import com.exam.microservices.inventory.command.commands.DeleteProductCommand;
import com.exam.microservices.inventory.command.commands.UpdateProductCommand;
import com.exam.microservices.inventory.command.commands.UpdateStockCommand;
import com.exam.microservices.inventory.common.dtos.ProductRequestDTO;
import com.exam.microservices.inventory.common.dtos.UpdateStockDTO;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * Product Command Controller
 * Handles HTTP requests for product commands (Create, Update, Delete)
 */
@RestController
@RequestMapping("/commands/products")
@RequiredArgsConstructor
@Slf4j
public class ProductCommandController {

    private final CommandGateway commandGateway;

    /**
     * Create a new product
     */
    @PostMapping
    public CompletableFuture<ResponseEntity<String>> createProduct(
            @Valid @RequestBody ProductRequestDTO request) {
        
        log.info("Creating product: {}", request.getName());
        
        String productId = UUID.randomUUID().toString();
        
        CreateProductCommand command = CreateProductCommand.builder()
                .id(productId)
                .name(request.getName())
                .description(request.getDescription())
                .price(request.getPrice())
                .quantity(request.getQuantity())
                .status(request.getStatus())
                .categoryId(request.getCategoryId())
                .build();

        return commandGateway.send(command)
                .thenApply(result -> ResponseEntity.status(HttpStatus.CREATED).body(productId))
                .exceptionally(ex -> {
                    log.error("Error creating product: {}", ex.getMessage());
                    return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                            .body("Error: " + ex.getMessage());
                });
    }

    /**
     * Update an existing product
     */
    @PutMapping("/{id}")
    public CompletableFuture<ResponseEntity<String>> updateProduct(
            @PathVariable String id,
            @Valid @RequestBody ProductRequestDTO request) {
        
        log.info("Updating product ID: {}", id);
        
        UpdateProductCommand command = UpdateProductCommand.builder()
                .id(id)
                .name(request.getName())
                .description(request.getDescription())
                .price(request.getPrice())
                .quantity(request.getQuantity())
                .status(request.getStatus())
                .categoryId(request.getCategoryId())
                .build();

        return commandGateway.send(command)
                .thenApply(result -> ResponseEntity.ok("Product updated successfully"))
                .exceptionally(ex -> {
                    log.error("Error updating product: {}", ex.getMessage());
                    return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                            .body("Error: " + ex.getMessage());
                });
    }

    /**
     * Update product stock
     */
    @PatchMapping("/{id}/stock")
    public CompletableFuture<ResponseEntity<String>> updateStock(
            @PathVariable String id,
            @Valid @RequestBody UpdateStockDTO request) {
        
        log.info("Updating stock for product ID: {}", id);
        
        UpdateStockCommand command = UpdateStockCommand.builder()
                .productId(id)
                .quantity(request.getQuantity())
                .build();

        return commandGateway.send(command)
                .thenApply(result -> ResponseEntity.ok("Stock updated successfully"))
                .exceptionally(ex -> {
                    log.error("Error updating stock: {}", ex.getMessage());
                    return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                            .body("Error: " + ex.getMessage());
                });
    }

    /**
     * Delete a product
     */
    @DeleteMapping("/{id}")
    public CompletableFuture<ResponseEntity<String>> deleteProduct(@PathVariable String id) {
        log.info("Deleting product ID: {}", id);
        
        DeleteProductCommand command = new DeleteProductCommand(id);

        return commandGateway.send(command)
                .thenApply(result -> ResponseEntity.ok("Product deleted successfully"))
                .exceptionally(ex -> {
                    log.error("Error deleting product: {}", ex.getMessage());
                    return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                            .body("Error: " + ex.getMessage());
                });
    }
}

