package com.web.ecommerce_backend.product.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

public record ProductUpdateRequestDto(
        @Size(max = 150)
        @Pattern(regexp = ".*\\.*",
        message = "Product name cannot be blank")
        String name,

        String description,

        @DecimalMin("0.01")BigDecimal price,

        @Min(0) Integer stockQuantity
        ) {
}
