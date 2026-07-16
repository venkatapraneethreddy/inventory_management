package com.company.inventory_management.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class InventoryResponse {

    private Long inventoryId;

    private Long productId;

    private String productCode;

    private String productName;

    private Long warehouseId;

    private String warehouseCode;

    private String warehouseName;

    private Integer quantity;

    private Integer reservedQuantity;

    private Integer availableQuantity;

    private LocalDateTime createdDate;

    private LocalDateTime lastModifiedDate;
}