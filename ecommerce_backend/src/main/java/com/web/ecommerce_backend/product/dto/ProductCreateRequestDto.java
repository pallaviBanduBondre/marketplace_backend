package com.web.ecommerce_backend.product.dto;

import jakarta.validation.constraints.*;


import java.math.BigDecimal;


public record ProductCreateRequestDto(
        @NotBlank(message = "Product name is required")
        @Size(max = 150)
        String name,

        String description,

        @NotNull(message = "Product price is required")
        @DecimalMin(value = "0.01", message = "Price must be greater than zero")
        BigDecimal price,

        @NotNull(message = "Stock quantity is required")
        @Min(value = 0, message = "Stock cannot be negative")
        Integer stockQuantity) {
}
