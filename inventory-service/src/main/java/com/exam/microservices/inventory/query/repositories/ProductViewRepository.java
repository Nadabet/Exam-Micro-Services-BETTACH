package com.exam.microservices.inventory.query.repositories;

import com.exam.microservices.inventory.common.enums.ProductStatus;
import com.exam.microservices.inventory.query.entities.ProductView;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Product View Repository
 * Repository for querying product read models
 */
@Repository
public interface ProductViewRepository extends JpaRepository<ProductView, String> {

    List<ProductView> findByCategoryId(String categoryId);

    List<ProductView> findByStatus(ProductStatus status);

    List<ProductView> findByNameContainingIgnoreCase(String name);
}

