package com.exam.microservices.inventory.common.enums;

/**
 * Product Status Enumeration
 * Represents the different states a product can have in the inventory
 */
public enum ProductStatus {
    AVAILABLE,       // Product is available for sale
    OUT_OF_STOCK,    // Product is temporarily out of stock
    IN_PRODUCTION,   // Product is being manufactured
    DISCONTINUED     // Product is no longer available
}

