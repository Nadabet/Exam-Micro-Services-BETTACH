package com.exam.microservices.inventory.query.queries;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Get Product By ID Query
 * Query to retrieve a specific product by its ID
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class GetProductByIdQuery {
    private String id;
}

