package com.company.inventory_management.service.impl;

import com.company.inventory_management.constants.ErrorMessages;
import com.company.inventory_management.dto.request.CreateInventoryRequest;
import com.company.inventory_management.dto.request.UpdateInventoryQuantityRequest;
import com.company.inventory_management.dto.response.InventoryResponse;
import com.company.inventory_management.entity.Inventory;
import com.company.inventory_management.entity.Product;
import com.company.inventory_management.entity.Warehouse;
import com.company.inventory_management.exception.DuplicateInventoryException;
import com.company.inventory_management.mapper.InventoryMapper;
import com.company.inventory_management.repository.InventoryRepository;
import com.company.inventory_management.service.InventoryService;
import com.company.inventory_management.service.internal.InventoryLookupService;
import com.company.inventory_management.service.internal.ProductLookupService;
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
public class InventoryServiceImpl implements InventoryService {

    private final InventoryRepository inventoryRepository;

    private final ProductLookupService productLookupService;

    private final WarehouseLookupService warehouseLookupService;

    private final InventoryLookupService inventoryLookupService;

    private final InventoryMapper inventoryMapper;

    @Override
    public InventoryResponse createInventory(CreateInventoryRequest request) {

        log.info("Creating inventory for product {} in warehouse {}",
                request.getProductId(),
                request.getWarehouseId());

        validateDuplicateInventory(
                request.getProductId(),
                request.getWarehouseId());

        Product product =
                productLookupService.getProduct(
                        request.getProductId());

        Warehouse warehouse =
                warehouseLookupService.getWarehouse(
                        request.getWarehouseId());

        Inventory inventory =
                Inventory.builder()
                        .product(product)
                        .warehouse(warehouse)
                        .quantity(request.getQuantity())
                        .reservedQuantity(0)
                        .build();

        Inventory savedInventory =
                inventoryRepository.save(inventory);

        log.info("Inventory created successfully : {}",
                savedInventory.getId());

        return inventoryMapper.toResponse(savedInventory);
    }

    @Override
    public InventoryResponse updateQuantity(
            Long inventoryId,
            UpdateInventoryQuantityRequest request) {

        log.info("Updating inventory quantity : {}",
                inventoryId);

        Inventory inventory =
                inventoryLookupService.getInventory(
                        inventoryId);

        inventory.setQuantity(request.getQuantity());

        log.info("Inventory updated successfully : {}",
                inventoryId);

        return inventoryMapper.toResponse(inventory);
    }

    @Override
    @Transactional(readOnly = true)
    public InventoryResponse getInventory(
            Long inventoryId) {

        return inventoryMapper.toResponse(
                inventoryLookupService.getInventory(
                        inventoryId));
    }

    @Override
    @Transactional(readOnly = true)
    public List<InventoryResponse> getProductInventories(
            Long productId) {

        return inventoryRepository
                .findAllByProductId(productId)
                .stream()
                .map(inventoryMapper::toResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<InventoryResponse> getWarehouseInventories(
            Long warehouseId) {

        return inventoryRepository
                .findAllByWarehouseId(warehouseId)
                .stream()
                .map(inventoryMapper::toResponse)
                .toList();
    }

    @Override
    public void deleteInventory(Long inventoryId) {

        log.info("Deleting inventory : {}", inventoryId);

        Inventory inventory =
                inventoryLookupService.getInventory(
                        inventoryId);

        inventoryRepository.delete(inventory);

        log.info("Inventory deleted successfully : {}",
                inventoryId);
    }

    /**
     * Helper Methods
     */

    private void validateDuplicateInventory(
            Long productId,
            Long warehouseId) {

        if (inventoryRepository.existsByProductIdAndWarehouseId(
                productId,
                warehouseId)) {

            throw new DuplicateInventoryException(
                    ErrorMessages.INVENTORY_ALREADY_EXISTS);
        }
    }
}