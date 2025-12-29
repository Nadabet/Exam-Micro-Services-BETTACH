package com.exam.microservices.inventory.query.repositories;

import com.exam.microservices.inventory.query.entities.CategoryView;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Category View Repository
 * Repository for querying category read models
 */
@Repository
public interface CategoryViewRepository extends JpaRepository<CategoryView, String> {
}

