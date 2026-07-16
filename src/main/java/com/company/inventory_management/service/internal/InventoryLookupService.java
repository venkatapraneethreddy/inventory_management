package com.company.inventory_management.service.internal;

import com.company.inventory_management.constants.ErrorMessages;
import com.company.inventory_management.entity.Inventory;
import com.company.inventory_management.exception.ResourceNotFoundException;
import com.company.inventory_management.repository.InventoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class InventoryLookupService {

    private final InventoryRepository inventoryRepository;

    public Inventory getInventory(Long inventoryId) {

        return inventoryRepository.findById(inventoryId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                ErrorMessages.INVENTORY_NOT_FOUND));
    }
}