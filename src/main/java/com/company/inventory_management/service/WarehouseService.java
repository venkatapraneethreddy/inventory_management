package com.company.inventory_management.service;

import com.company.inventory_management.dto.request.CreateWarehouseRequest;
import com.company.inventory_management.dto.request.UpdateWarehouseRequest;
import com.company.inventory_management.dto.response.WarehouseResponse;

import java.util.List;

public interface WarehouseService {

    WarehouseResponse createWarehouse(
            CreateWarehouseRequest request);

    WarehouseResponse updateWarehouse(
            Long id,
            UpdateWarehouseRequest request);

    WarehouseResponse getWarehouse(
            Long id);

    List<WarehouseResponse> getAllWarehouses();

    void deleteWarehouse(
            Long id);

}