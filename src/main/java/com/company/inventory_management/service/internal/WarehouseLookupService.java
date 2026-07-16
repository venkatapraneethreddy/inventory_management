package com.company.inventory_management.service.internal;

import com.company.inventory_management.constants.ErrorMessages;
import com.company.inventory_management.entity.Warehouse;
import com.company.inventory_management.exception.ResourceNotFoundException;
import com.company.inventory_management.repository.WarehouseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class WarehouseLookupService {

    private final WarehouseRepository warehouseRepository;

    public Warehouse getWarehouse(Long id) {

        return warehouseRepository
                .findByIdAndIsDeletedFalse(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                ErrorMessages.WAREHOUSE_NOT_FOUND));
    }

    public Warehouse getWarehouseByCode(String warehouseCode) {

        return warehouseRepository
                .findByWarehouseCodeAndIsDeletedFalse(warehouseCode)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                ErrorMessages.WAREHOUSE_NOT_FOUND));
    }

}