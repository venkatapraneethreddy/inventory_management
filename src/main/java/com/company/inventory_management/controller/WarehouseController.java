package com.company.inventory_management.controller;

import com.company.inventory_management.dto.request.CreateWarehouseRequest;
import com.company.inventory_management.dto.request.UpdateWarehouseRequest;
import com.company.inventory_management.dto.response.ApiResponse;
import com.company.inventory_management.dto.response.WarehouseResponse;
import com.company.inventory_management.service.WarehouseService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/warehouses")
@RequiredArgsConstructor
public class WarehouseController {

    private final WarehouseService warehouseService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ApiResponse<WarehouseResponse> createWarehouse(
            @Valid @RequestBody CreateWarehouseRequest request) {

        return ApiResponse.<WarehouseResponse>builder()
                .success(true)
                .message("Warehouse created successfully")
                .data(warehouseService.createWarehouse(request))
                .build();
    }

    @GetMapping("/{id}")
    public ApiResponse<WarehouseResponse> getWarehouse(
            @PathVariable Long id) {

        return ApiResponse.<WarehouseResponse>builder()
                .success(true)
                .message("Warehouse fetched successfully")
                .data(warehouseService.getWarehouse(id))
                .build();
    }

    @GetMapping
    public ApiResponse<List<WarehouseResponse>> getAllWarehouses() {

        return ApiResponse.<List<WarehouseResponse>>builder()
                .success(true)
                .message("Warehouses fetched successfully")
                .data(warehouseService.getAllWarehouses())
                .build();
    }

    @PutMapping("/{id}")
    public ApiResponse<WarehouseResponse> updateWarehouse(
            @PathVariable Long id,
            @Valid @RequestBody UpdateWarehouseRequest request) {

        return ApiResponse.<WarehouseResponse>builder()
                .success(true)
                .message("Warehouse updated successfully")
                .data(warehouseService.updateWarehouse(id, request))
                .build();
    }

    @DeleteMapping("/{id}")
    public ApiResponse<Void> deleteWarehouse(
            @PathVariable Long id) {

        warehouseService.deleteWarehouse(id);

        return ApiResponse.<Void>builder()
                .success(true)
                .message("Warehouse deleted successfully")
                .build();
    }
}