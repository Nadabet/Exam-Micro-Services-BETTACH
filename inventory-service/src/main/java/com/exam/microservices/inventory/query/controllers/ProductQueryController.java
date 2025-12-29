package com.exam.microservices.inventory.query.controllers;

import com.exam.microservices.inventory.common.dtos.ProductResponseDTO;
import com.exam.microservices.inventory.common.enums.ProductStatus;
import com.exam.microservices.inventory.query.entities.ProductView;
import com.exam.microservices.inventory.query.queries.GetAllProductsQuery;
import com.exam.microservices.inventory.query.queries.GetProductByIdQuery;
import com.exam.microservices.inventory.query.queries.GetProductsByCategoryQuery;
import com.exam.microservices.inventory.query.queries.GetProductsByStatusQuery;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;

/**
 * Product Query Controller
 * Handles HTTP requests for product queries (Read operations)
 */
@RestController
@RequestMapping("/queries/products")
@RequiredArgsConstructor
@Slf4j
public class ProductQueryController {

    private final QueryGateway queryGateway;

    /**
     * Get all products
     */
    @GetMapping
    public CompletableFuture<ResponseEntity<List<ProductResponseDTO>>> getAllProducts() {
        log.info("Fetching all products");
        
        return queryGateway.query(
                new GetAllProductsQuery(),
                ResponseTypes.multipleInstancesOf(ProductView.class)
        ).thenApply(products -> ResponseEntity.ok(
                products.stream()
                        .map(this::mapToDTO)
                        .collect(Collectors.toList())
        ));
    }

    /**
     * Get product by ID
     */
    @GetMapping("/{id}")
    public CompletableFuture<ResponseEntity<ProductResponseDTO>> getProductById(@PathVariable String id) {
        log.info("Fetching product with ID: {}", id);
        
        return queryGateway.query(
                new GetProductByIdQuery(id),
                ResponseTypes.instanceOf(ProductView.class)
        ).thenApply(product -> {
            if (product != null) {
                return ResponseEntity.ok(mapToDTO(product));
            } else {
                return ResponseEntity.notFound().build();
            }
        });
    }

    /**
     * Get products by category
     */
    @GetMapping("/category/{categoryId}")
    public CompletableFuture<ResponseEntity<List<ProductResponseDTO>>> getProductsByCategory(
            @PathVariable String categoryId) {
        
        log.info("Fetching products for category: {}", categoryId);
        
        return queryGateway.query(
                new GetProductsByCategoryQuery(categoryId),
                ResponseTypes.multipleInstancesOf(ProductView.class)
        ).thenApply(products -> ResponseEntity.ok(
                products.stream()
                        .map(this::mapToDTO)
                        .collect(Collectors.toList())
        ));
    }

    /**
     * Get products by status
     */
    @GetMapping("/status/{status}")
    public CompletableFuture<ResponseEntity<List<ProductResponseDTO>>> getProductsByStatus(
            @PathVariable ProductStatus status) {
        
        log.info("Fetching products with status: {}", status);
        
        return queryGateway.query(
                new GetProductsByStatusQuery(status),
                ResponseTypes.multipleInstancesOf(ProductView.class)
        ).thenApply(products -> ResponseEntity.ok(
                products.stream()
                        .map(this::mapToDTO)
                        .collect(Collectors.toList())
        ));
    }

    /**
     * Map ProductView to ProductResponseDTO
     */
    private ProductResponseDTO mapToDTO(ProductView product) {
        return ProductResponseDTO.builder()
                .id(product.getId())
                .name(product.getName())
                .description(product.getDescription())
                .price(product.getPrice())
                .quantity(product.getQuantity())
                .status(product.getStatus())
                .categoryId(product.getCategoryId())
                .createdAt(product.getCreatedAt())
                .updatedAt(product.getUpdatedAt())
                .build();
    }
}

