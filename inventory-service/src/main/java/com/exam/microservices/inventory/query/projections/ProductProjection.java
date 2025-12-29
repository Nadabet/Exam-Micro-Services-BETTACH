package com.exam.microservices.inventory.query.projections;

import com.exam.microservices.inventory.command.events.ProductCreatedEvent;
import com.exam.microservices.inventory.command.events.ProductDeletedEvent;
import com.exam.microservices.inventory.command.events.ProductUpdatedEvent;
import com.exam.microservices.inventory.command.events.StockUpdatedEvent;
import com.exam.microservices.inventory.common.enums.ProductStatus;
import com.exam.microservices.inventory.query.entities.ProductView;
import com.exam.microservices.inventory.query.queries.GetAllProductsQuery;
import com.exam.microservices.inventory.query.queries.GetProductByIdQuery;
import com.exam.microservices.inventory.query.queries.GetProductsByCategoryQuery;
import com.exam.microservices.inventory.query.queries.GetProductsByStatusQuery;
import com.exam.microservices.inventory.query.repositories.ProductViewRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.axonframework.eventhandling.EventHandler;
import org.axonframework.queryhandling.QueryHandler;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

/**
 * Product Projection
 * Handles events to update the read model and handles queries
 */
@Component
@RequiredArgsConstructor
@Slf4j
public class ProductProjection {

    private final ProductViewRepository productViewRepository;

    /**
     * Event Handler for ProductCreatedEvent
     * Creates a new product view when a product is created
     */
    @EventHandler
    public void on(ProductCreatedEvent event) {
        log.info("Handling ProductCreatedEvent for product: {}", event.getName());
        
        ProductView productView = ProductView.builder()
                .id(event.getId())
                .name(event.getName())
                .description(event.getDescription())
                .price(event.getPrice())
                .quantity(event.getQuantity())
                .status(event.getStatus())
                .categoryId(event.getCategoryId())
                .createdAt(event.getCreatedAt())
                .updatedAt(event.getCreatedAt())
                .build();

        productViewRepository.save(productView);
        log.info("Product view created with ID: {}", event.getId());
    }

    /**
     * Event Handler for ProductUpdatedEvent
     * Updates an existing product view
     */
    @EventHandler
    public void on(ProductUpdatedEvent event) {
        log.info("Handling ProductUpdatedEvent for product ID: {}", event.getId());
        
        Optional<ProductView> optionalProduct = productViewRepository.findById(event.getId());
        
        if (optionalProduct.isPresent()) {
            ProductView productView = optionalProduct.get();
            productView.setName(event.getName());
            productView.setDescription(event.getDescription());
            productView.setPrice(event.getPrice());
            productView.setQuantity(event.getQuantity());
            productView.setStatus(event.getStatus());
            productView.setCategoryId(event.getCategoryId());
            productView.setUpdatedAt(event.getUpdatedAt());
            
            productViewRepository.save(productView);
            log.info("Product view updated with ID: {}", event.getId());
        } else {
            log.warn("Product view not found for ID: {}", event.getId());
        }
    }

    /**
     * Event Handler for StockUpdatedEvent
     * Updates product stock in the view
     */
    @EventHandler
    public void on(StockUpdatedEvent event) {
        log.info("Handling StockUpdatedEvent for product ID: {}", event.getProductId());
        
        Optional<ProductView> optionalProduct = productViewRepository.findById(event.getProductId());
        
        if (optionalProduct.isPresent()) {
            ProductView productView = optionalProduct.get();
            productView.setQuantity(event.getQuantity());
            productView.setUpdatedAt(event.getUpdatedAt());
            
            // Update status based on quantity
            if (event.getQuantity() == 0) {
                productView.setStatus(ProductStatus.OUT_OF_STOCK);
            } else if (event.getQuantity() > 0 && productView.getStatus() == ProductStatus.OUT_OF_STOCK) {
                productView.setStatus(ProductStatus.AVAILABLE);
            }
            
            productViewRepository.save(productView);
            log.info("Product stock updated for ID: {}", event.getProductId());
        } else {
            log.warn("Product view not found for ID: {}", event.getProductId());
        }
    }

    /**
     * Event Handler for ProductDeletedEvent
     * Deletes a product view
     */
    @EventHandler
    public void on(ProductDeletedEvent event) {
        log.info("Handling ProductDeletedEvent for product ID: {}", event.getId());
        productViewRepository.deleteById(event.getId());
        log.info("Product view deleted with ID: {}", event.getId());
    }

    /**
     * Query Handler for GetAllProductsQuery
     */
    @QueryHandler
    public List<ProductView> handle(GetAllProductsQuery query) {
        log.info("Handling GetAllProductsQuery");
        return productViewRepository.findAll();
    }

    /**
     * Query Handler for GetProductByIdQuery
     */
    @QueryHandler
    public ProductView handle(GetProductByIdQuery query) {
        log.info("Handling GetProductByIdQuery for ID: {}", query.getId());
        return productViewRepository.findById(query.getId())
                .orElse(null);
    }

    /**
     * Query Handler for GetProductsByCategoryQuery
     */
    @QueryHandler
    public List<ProductView> handle(GetProductsByCategoryQuery query) {
        log.info("Handling GetProductsByCategoryQuery for category: {}", query.getCategoryId());
        return productViewRepository.findByCategoryId(query.getCategoryId());
    }

    /**
     * Query Handler for GetProductsByStatusQuery
     */
    @QueryHandler
    public List<ProductView> handle(GetProductsByStatusQuery query) {
        log.info("Handling GetProductsByStatusQuery for status: {}", query.getStatus());
        return productViewRepository.findByStatus(query.getStatus());
    }
}

