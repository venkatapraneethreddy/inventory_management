package com.company.inventory_management.service.impl;

import com.company.inventory_management.constants.ErrorMessages;
import com.company.inventory_management.dto.request.CreateWarehouseRequest;
import com.company.inventory_management.dto.request.UpdateWarehouseRequest;
import com.company.inventory_management.dto.response.WarehouseResponse;
import com.company.inventory_management.entity.Warehouse;
import com.company.inventory_management.enums.WarehouseStatus;
import com.company.inventory_management.exception.DuplicateWarehouseException;
import com.company.inventory_management.mapper.WarehouseMapper;
import com.company.inventory_management.repository.WarehouseRepository;
import com.company.inventory_management.service.WarehouseService;
import com.company.inventory_management.service.internal.WarehouseLookupService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
@Slf4j
public class WarehouseServiceImpl implements WarehouseService {

    private final WarehouseRepository warehouseRepository;
    private final WarehouseMapper warehouseMapper;
    private final WarehouseLookupService warehouseLookupService;

    @Override
    public WarehouseResponse createWarehouse(CreateWarehouseRequest request) {

        log.info("Creating warehouse with code : {}", request.getWarehouseCode());

        validateWarehouse(request);

        Warehouse warehouse = warehouseMapper.toEntity(request);

        Warehouse savedWarehouse = warehouseRepository.save(warehouse);

        log.info("Warehouse created successfully : {}", savedWarehouse.getId());

        return warehouseMapper.toResponse(savedWarehouse);
    }

    @Override
    public WarehouseResponse updateWarehouse(Long id,
                                             UpdateWarehouseRequest request) {

        log.info("Updating warehouse : {}", id);

        Warehouse warehouse = warehouseLookupService.getWarehouse(id);

        warehouseMapper.updateEntity(request, warehouse);

        Warehouse updatedWarehouse = warehouseRepository.save(warehouse);

        log.info("Warehouse updated successfully : {}", id);

        return warehouseMapper.toResponse(updatedWarehouse);
    }

    @Override
    @Transactional(readOnly = true)
    public WarehouseResponse getWarehouse(Long id) {

        log.info("Fetching warehouse : {}", id);

        Warehouse warehouse = warehouseLookupService.getWarehouse(id);

        return warehouseMapper.toResponse(warehouse);
    }

    @Override
    @Transactional(readOnly = true)
    public List<WarehouseResponse> getAllWarehouses() {

        log.info("Fetching all warehouses");

        return warehouseRepository.findAllByIsDeletedFalse()
                .stream()
                .map(warehouseMapper::toResponse)
                .toList();
    }

    @Override
    public void deleteWarehouse(Long id) {

        log.info("Deleting warehouse : {}", id);

        Warehouse warehouse = warehouseLookupService.getWarehouse(id);

        warehouse.setIsDeleted(true);
        warehouse.setStatus(WarehouseStatus.INACTIVE);

        warehouseRepository.save(warehouse);

        log.info("Warehouse deleted successfully : {}", id);
    }

    /**
     * Helper Methods
     */

    private void validateWarehouse(CreateWarehouseRequest request) {

        if (warehouseRepository.existsByWarehouseCodeAndIsDeletedFalse(
                request.getWarehouseCode())) {

            throw new DuplicateWarehouseException(
                    ErrorMessages.WAREHOUSE_CODE_EXISTS);
        }
    }
}