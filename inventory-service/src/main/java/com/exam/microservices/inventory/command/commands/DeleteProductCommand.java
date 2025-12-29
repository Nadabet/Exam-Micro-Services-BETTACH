package com.exam.microservices.inventory.command.commands;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

/**
 * Delete Product Command
 * Command to delete a product from the inventory
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class DeleteProductCommand {

    @TargetAggregateIdentifier
    private String id;
}

