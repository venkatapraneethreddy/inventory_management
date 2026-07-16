package com.company.inventory_management.dto.request;

import com.company.inventory_management.enums.ProductStatus;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProductInventorySearchRequest {

    private String productCode;

    private String productName;

    private String category;

    private String brand;

    private Long warehouseId;

    private ProductStatus status;

    private BigDecimal minPurchasePrice;

    private BigDecimal maxPurchasePrice;

    private BigDecimal minSellingPrice;

    private BigDecimal maxSellingPrice;

    private Integer minQuantity;

    private Integer maxQuantity;

    @Builder.Default
    @PositiveOrZero
    private Integer page = 0;

    @Builder.Default
    @Positive
    private Integer size = 10;

    @Builder.Default
    private String sortBy = "productName";

    @Builder.Default
    private String direction = "ASC";
}