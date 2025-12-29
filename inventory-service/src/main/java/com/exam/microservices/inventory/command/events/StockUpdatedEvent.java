package com.exam.microservices.inventory.command.events;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * Stock Updated Event
 * Event published when product stock is updated
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class StockUpdatedEvent {

    private String productId;
    private Integer quantity;
    private LocalDateTime updatedAt;
}

