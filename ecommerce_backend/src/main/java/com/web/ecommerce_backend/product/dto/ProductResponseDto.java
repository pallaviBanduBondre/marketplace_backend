package com.web.ecommerce_backend.product.dto;

import com.web.ecommerce_backend.product.enums.ProductStatus;

import java.math.BigDecimal;
import java.time.Instant;

public record ProductResponseDto(
        Long id,
        String name,
        String description,
        BigDecimal price,
        Integer stockQuantity,
        ProductStatus status,
        Long sellerId,
        Instant createdAt,
        Instant updatedAt
) {
}
