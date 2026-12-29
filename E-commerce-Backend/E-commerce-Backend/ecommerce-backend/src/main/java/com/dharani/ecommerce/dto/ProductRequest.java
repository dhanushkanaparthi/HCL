package com.dharani.ecommerce.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public record ProductRequest(
        @NotBlank(message = "Product title is required")
        @Size(max = 160, message = "Title cannot exceed 160 characters")
        String title,

        @NotNull(message = "Product price is required")
        @DecimalMin(value = "0.01", message = "Price must be greater than zero")
        @Digits(integer = 8, fraction = 2, message = "Price can have at most 2 decimal places")
        BigDecimal price,

        @Size(max = 1000, message = "Description cannot exceed 1000 characters")
        String description,

        @Size(max = 100, message = "Category cannot exceed 100 characters")
        String category,

        @Size(max = 500, message = "Image URL cannot exceed 500 characters")
        String image
) {}
