package com.company.inventory_management.mapper;

import com.company.inventory_management.dto.response.InventoryResponse;
import com.company.inventory_management.entity.Inventory;
import org.springframework.stereotype.Component;

@Component
public class InventoryMapper {

    public InventoryResponse toResponse(Inventory inventory) {

        if (inventory == null) {
            return null;
        }

        return InventoryResponse.builder()
                .inventoryId(inventory.getId())

                .productId(inventory.getProduct().getId())
                .productCode(inventory.getProduct().getProductCode())
                .productName(inventory.getProduct().getProductName())

                .warehouseId(inventory.getWarehouse().getId())
                .warehouseCode(inventory.getWarehouse().getWarehouseCode())
                .warehouseName(inventory.getWarehouse().getWarehouseName())

                .quantity(inventory.getQuantity())
                .reservedQuantity(inventory.getReservedQuantity())
                .availableQuantity(
                        inventory.getQuantity()
                                - inventory.getReservedQuantity())

                .createdDate(inventory.getCreatedDate())
                .lastModifiedDate(inventory.getLastModifiedDate())
                .build();
    }
}