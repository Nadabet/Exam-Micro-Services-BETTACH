package com.exam.microservices.inventory.query.queries;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Get Products By Category Query
 * Query to retrieve products by category ID
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class GetProductsByCategoryQuery {
    private String categoryId;
}

