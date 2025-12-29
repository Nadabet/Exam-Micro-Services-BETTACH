package com.exam.microservices.inventory.command.commands;

import com.exam.microservices.inventory.common.enums.ProductStatus;
import lombok.Builder;
import lombok.Data;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

import java.math.BigDecimal;

/**
 * Create Product Command
 * Command to create a new product in the inventory
 */
@Data
@Builder
public class CreateProductCommand {

    @TargetAggregateIdentifier
    private String id;
    private String name;
    private String description;
    private BigDecimal price;
    private Integer quantity;
    private ProductStatus status;
    private String categoryId;
}

