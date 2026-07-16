package com.company.inventory_management.mapper;

import com.company.inventory_management.dto.request.CreateWarehouseRequest;
import com.company.inventory_management.dto.request.UpdateWarehouseRequest;
import com.company.inventory_management.dto.response.WarehouseResponse;
import com.company.inventory_management.entity.Warehouse;
import com.company.inventory_management.enums.WarehouseStatus;
import org.springframework.stereotype.Component;

@Component
public class WarehouseMapper {

    public Warehouse toEntity(CreateWarehouseRequest request) {

        return Warehouse.builder()
                .warehouseCode(request.getWarehouseCode())
                .warehouseName(request.getWarehouseName())
                .address(request.getAddress())
                .status(WarehouseStatus.ACTIVE)
                .build();
    }

    public void updateEntity(
            UpdateWarehouseRequest request,
            Warehouse warehouse) {

        warehouse.setWarehouseName(request.getWarehouseName());
        warehouse.setAddress(request.getAddress());
    }

    public WarehouseResponse toResponse(Warehouse warehouse) {

        return WarehouseResponse.builder()
                .id(warehouse.getId())
                .warehouseCode(warehouse.getWarehouseCode())
                .warehouseName(warehouse.getWarehouseName())
                .address(warehouse.getAddress())
                .status(warehouse.getStatus())
                .createdDate(warehouse.getCreatedDate())
                .lastModifiedDate(warehouse.getLastModifiedDate())
                .build();
    }
}