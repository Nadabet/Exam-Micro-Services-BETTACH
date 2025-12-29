package com.exam.microservices.inventory.query.queries;

import com.exam.microservices.inventory.common.enums.ProductStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Get Products By Status Query
 * Query to retrieve products by status
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class GetProductsByStatusQuery {
    private ProductStatus status;
}

