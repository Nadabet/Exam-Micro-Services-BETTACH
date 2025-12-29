package com.exam.microservices.inventory.command.events;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Product Deleted Event
 * Event published when a product is deleted
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductDeletedEvent {

    private String id;
}

