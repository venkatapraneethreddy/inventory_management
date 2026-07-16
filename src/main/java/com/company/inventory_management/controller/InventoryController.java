package com.company.inventory_management.controller;

import com.company.inventory_management.dto.request.CreateInventoryRequest;
import com.company.inventory_management.dto.request.UpdateInventoryQuantityRequest;
import com.company.inventory_management.dto.response.ApiResponse;
import com.company.inventory_management.dto.response.InventoryResponse;
import com.company.inventory_management.service.InventoryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/inventories")
@RequiredArgsConstructor
public class InventoryController {

    private final InventoryService inventoryService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ApiResponse<InventoryResponse> createInventory(
            @Valid @RequestBody CreateInventoryRequest request) {

        return ApiResponse.<InventoryResponse>builder()
                .success(true)
                .message("Inventory created successfully.")
                .data(inventoryService.createInventory(request))
                .build();
    }

    @GetMapping("/{inventoryId}")
    public ApiResponse<InventoryResponse> getInventory(
            @PathVariable Long inventoryId) {

        return ApiResponse.<InventoryResponse>builder()
                .success(true)
                .message("Inventory fetched successfully.")
                .data(inventoryService.getInventory(inventoryId))
                .build();
    }

    @GetMapping("/product/{productId}")
    public ApiResponse<List<InventoryResponse>> getProductInventories(
            @PathVariable Long productId) {

        return ApiResponse.<List<InventoryResponse>>builder()
                .success(true)
                .message("Product inventories fetched successfully.")
                .data(inventoryService.getProductInventories(productId))
                .build();
    }

    @GetMapping("/warehouse/{warehouseId}")
    public ApiResponse<List<InventoryResponse>> getWarehouseInventories(
            @PathVariable Long warehouseId) {

        return ApiResponse.<List<InventoryResponse>>builder()
                .success(true)
                .message("Warehouse inventories fetched successfully.")
                .data(inventoryService.getWarehouseInventories(warehouseId))
                .build();
    }

    @PatchMapping("/{inventoryId}/quantity")
    public ApiResponse<InventoryResponse> updateQuantity(
            @PathVariable Long inventoryId,
            @Valid @RequestBody UpdateInventoryQuantityRequest request) {

        return ApiResponse.<InventoryResponse>builder()
                .success(true)
                .message("Inventory quantity updated successfully.")
                .data(inventoryService.updateQuantity(inventoryId, request))
                .build();
    }

    @DeleteMapping("/{inventoryId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteInventory(
            @PathVariable Long inventoryId) {

        inventoryService.deleteInventory(inventoryId);
    }
}