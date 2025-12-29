package com.exam.microservices.inventory.query.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * Category View Entity (Query Side)
 * Represents the read model for product categories
 */
@Entity
@Table(name = "category_view")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CategoryView {

    @Id
    private String id;

    @Column(nullable = false, length = 100)
    private String name;

    @Column(length = 500)
    private String description;

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
}

