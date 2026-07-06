package com.company.inventory_management.dto.request;

import jakarta.validation.constraints.*;
import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CreateProductRequest {

    @NotBlank(message = "Product code is required")
    @Size(max = 50)
    private String productCode;

    @NotBlank(message = "Product name is required")
    @Size(max = 255)
    private String productName;
    private String category;

    private String brand;

    @Size(max = 1000)
    private String description;

    @NotNull(message = "Purchase price is required")
    @Positive(message = "Purchase price must be greater than zero")
    private BigDecimal purchasePrice;

    @NotNull(message = "Selling price is required")
    @Positive(message = "Selling price must be greater than zero")
    private BigDecimal sellingPrice;

    @NotNull(message = "Available quantity is required")
    @PositiveOrZero(message = "Available quantity cannot be negative")
    private Integer availableQuantity;

    @NotBlank(message = "Warehouse location is required")
    private String warehouseLocation;
}
