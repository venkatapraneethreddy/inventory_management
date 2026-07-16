package com.company.inventory_management.dto.response;

import com.company.inventory_management.enums.ProductStatus;
import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProductInventoryResponse {

    private Long productId;

    private String productCode;

    private String productName;

    private String category;

    private String brand;

    private Long inventoryId;

    private Long warehouseId;

    private String warehouseCode;

    private String warehouseName;

    private Integer quantity;

    private Integer reservedQuantity;

    private Integer availableQuantity;

    private BigDecimal purchasePrice;

    private BigDecimal sellingPrice;

    private ProductStatus status;
}