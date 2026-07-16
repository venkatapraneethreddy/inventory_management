package com.company.inventory_management.dto.request;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import lombok.*;

import java.math.BigDecimal;
import java.util.List;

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
    @Size(min = 3, max = 255)
    private String productName;

    @NotBlank(message = "Category is required")
    @Size(max = 100)
    private String category;

    @NotBlank
    @Size(max = 100)
    private String brand;

    @Size(max = 1000)
    private String description;

    @NotNull(message = "Purchase price is required")
    @Positive(message = "Purchase price must be greater than zero")
    private BigDecimal purchasePrice;

    @NotNull(message = "Selling price is required")
    @Positive(message = "Selling price must be greater than zero")
    private BigDecimal sellingPrice;
}
