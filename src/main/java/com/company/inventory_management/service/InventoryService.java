package com.company.inventory_management.service;

import com.company.inventory_management.dto.request.CreateInventoryRequest;
import com.company.inventory_management.dto.request.UpdateInventoryQuantityRequest;
import com.company.inventory_management.dto.response.InventoryResponse;

import java.util.List;

public interface InventoryService {

    InventoryResponse createInventory(
            CreateInventoryRequest request);

    InventoryResponse updateQuantity(
            Long inventoryId,
            UpdateInventoryQuantityRequest request);

    InventoryResponse getInventory(
            Long inventoryId);

    List<InventoryResponse> getProductInventories(
            Long productId);

    List<InventoryResponse> getWarehouseInventories(
            Long warehouseId);

    void deleteInventory(
            Long inventoryId);
}