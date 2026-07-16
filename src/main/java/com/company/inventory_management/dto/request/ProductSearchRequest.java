package com.company.inventory_management.dto.request;

import com.company.inventory_management.enums.ProductStatus;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ProductSearchRequest {

    private String productName;

    private String category;

    private String brand;

    private ProductStatus status;

    private String warehouseLocation;

    @PositiveOrZero
    private BigDecimal minPrice;

    @PositiveOrZero
    private BigDecimal maxPrice;

    @PositiveOrZero
    private Integer minQuantity;

    @PositiveOrZero
    private Integer maxQuantity;

    @Builder.Default
    @PositiveOrZero
    private Integer page = 0;

    @Builder.Default
    @Positive
    @Max(100)
    private Integer size = 10;

    @Builder.Default
    private String sortBy = "productName";

    @Builder.Default
    private String direction = "ASC";
}
