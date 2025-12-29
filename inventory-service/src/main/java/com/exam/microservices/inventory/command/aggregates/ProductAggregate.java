package com.exam.microservices.inventory.command.aggregates;

import com.exam.microservices.inventory.command.commands.CreateProductCommand;
import com.exam.microservices.inventory.command.commands.DeleteProductCommand;
import com.exam.microservices.inventory.command.commands.UpdateProductCommand;
import com.exam.microservices.inventory.command.commands.UpdateStockCommand;
import com.exam.microservices.inventory.command.events.ProductCreatedEvent;
import com.exam.microservices.inventory.command.events.ProductDeletedEvent;
import com.exam.microservices.inventory.command.events.ProductUpdatedEvent;
import com.exam.microservices.inventory.command.events.StockUpdatedEvent;
import com.exam.microservices.inventory.common.enums.ProductStatus;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Product Aggregate
 * Handles commands and applies events for product management
 */
@Aggregate
@NoArgsConstructor
@Slf4j
public class ProductAggregate {

    @AggregateIdentifier
    private String id;
    private String name;
    private String description;
    private BigDecimal price;
    private Integer quantity;
    private ProductStatus status;
    private String categoryId;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    /**
     * Command Handler for CreateProductCommand
     */
    @CommandHandler
    public ProductAggregate(CreateProductCommand command) {
        log.info("Handling CreateProductCommand for product: {}", command.getName());

        // Business validation
        if (command.getPrice().compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Price must be greater than zero");
        }

        if (command.getQuantity() < 0) {
            throw new IllegalArgumentException("Quantity cannot be negative");
        }

        // Publish event
        ProductCreatedEvent event = ProductCreatedEvent.builder()
                .id(command.getId())
                .name(command.getName())
                .description(command.getDescription())
                .price(command.getPrice())
                .quantity(command.getQuantity())
                .status(command.getStatus())
                .categoryId(command.getCategoryId())
                .createdAt(LocalDateTime.now())
                .build();

        AggregateLifecycle.apply(event);
    }

    /**
     * Command Handler for UpdateProductCommand
     */
    @CommandHandler
    public void handle(UpdateProductCommand command) {
        log.info("Handling UpdateProductCommand for product ID: {}", command.getId());

        // Business validation
        if (command.getPrice().compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Price must be greater than zero");
        }

        if (command.getQuantity() < 0) {
            throw new IllegalArgumentException("Quantity cannot be negative");
        }

        // Publish event
        ProductUpdatedEvent event = ProductUpdatedEvent.builder()
                .id(command.getId())
                .name(command.getName())
                .description(command.getDescription())
                .price(command.getPrice())
                .quantity(command.getQuantity())
                .status(command.getStatus())
                .categoryId(command.getCategoryId())
                .updatedAt(LocalDateTime.now())
                .build();

        AggregateLifecycle.apply(event);
    }

    /**
     * Command Handler for UpdateStockCommand
     */
    @CommandHandler
    public void handle(UpdateStockCommand command) {
        log.info("Handling UpdateStockCommand for product ID: {}", command.getProductId());

        if (command.getQuantity() < 0) {
            throw new IllegalArgumentException("Quantity cannot be negative");
        }

        StockUpdatedEvent event = StockUpdatedEvent.builder()
                .productId(command.getProductId())
                .quantity(command.getQuantity())
                .updatedAt(LocalDateTime.now())
                .build();

        AggregateLifecycle.apply(event);
    }

    /**
     * Command Handler for DeleteProductCommand
     */
    @CommandHandler
    public void handle(DeleteProductCommand command) {
        log.info("Handling DeleteProductCommand for product ID: {}", command.getId());

        ProductDeletedEvent event = new ProductDeletedEvent(command.getId());
        AggregateLifecycle.apply(event);
    }

    /**
     * Event Sourcing Handler for ProductCreatedEvent
     */
    @EventSourcingHandler
    public void on(ProductCreatedEvent event) {
        log.info("Applying ProductCreatedEvent for product: {}", event.getName());
        this.id = event.getId();
        this.name = event.getName();
        this.description = event.getDescription();
        this.price = event.getPrice();
        this.quantity = event.getQuantity();
        this.status = event.getStatus();
        this.categoryId = event.getCategoryId();
        this.createdAt = event.getCreatedAt();
        this.updatedAt = event.getCreatedAt();
    }

    /**
     * Event Sourcing Handler for ProductUpdatedEvent
     */
    @EventSourcingHandler
    public void on(ProductUpdatedEvent event) {
        log.info("Applying ProductUpdatedEvent for product ID: {}", event.getId());
        this.name = event.getName();
        this.description = event.getDescription();
        this.price = event.getPrice();
        this.quantity = event.getQuantity();
        this.status = event.getStatus();
        this.categoryId = event.getCategoryId();
        this.updatedAt = event.getUpdatedAt();
    }

    /**
     * Event Sourcing Handler for StockUpdatedEvent
     */
    @EventSourcingHandler
    public void on(StockUpdatedEvent event) {
        log.info("Applying StockUpdatedEvent for product ID: {}", event.getProductId());
        this.quantity = event.getQuantity();
        this.updatedAt = event.getUpdatedAt();

        // Update status based on quantity
        if (this.quantity == 0) {
            this.status = ProductStatus.OUT_OF_STOCK;
        } else if (this.quantity > 0 && this.status == ProductStatus.OUT_OF_STOCK) {
            this.status = ProductStatus.AVAILABLE;
        }
    }

    /**
     * Event Sourcing Handler for ProductDeletedEvent
     */
    @EventSourcingHandler
    public void on(ProductDeletedEvent event) {
        log.info("Applying ProductDeletedEvent for product ID: {}", event.getId());
        // Mark aggregate as deleted
        AggregateLifecycle.markDeleted();
    }
}

