package com.exam.microservices.inventory.command.commands;

import lombok.Builder;
import lombok.Data;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

/**
 * Update Stock Command
 * Command to update product stock quantity
 */
@Data
@Builder
public class UpdateStockCommand {

    @TargetAggregateIdentifier
    private String productId;
    private Integer quantity;
}

