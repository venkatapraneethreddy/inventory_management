package com.company.inventory_management.mapper;

import com.company.inventory_management.dto.response.ProductInventoryResponse;
import com.company.inventory_management.entity.Inventory;
import org.springframework.stereotype.Component;

@Component
public class ProductInventoryMapper {

    public ProductInventoryResponse toResponse(Inventory inventory) {

        return ProductInventoryResponse.builder()
                .productId(inventory.getProduct().getId())
                .productCode(inventory.getProduct().getProductCode())
                .productName(inventory.getProduct().getProductName())
                .category(inventory.getProduct().getCategory())
                .brand(inventory.getProduct().getBrand())

                .inventoryId(inventory.getId())

                .warehouseId(inventory.getWarehouse().getId())
                .warehouseCode(inventory.getWarehouse().getWarehouseCode())
                .warehouseName(inventory.getWarehouse().getWarehouseName())

                .quantity(inventory.getQuantity())
                .reservedQuantity(inventory.getReservedQuantity())
                .availableQuantity(
                        inventory.getQuantity() - inventory.getReservedQuantity())

                .purchasePrice(inventory.getProduct().getPurchasePrice())
                .sellingPrice(inventory.getProduct().getSellingPrice())
                .status(inventory.getProduct().getStatus())
                .build();
    }
}