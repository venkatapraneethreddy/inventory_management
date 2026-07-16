package com.company.inventory_management.service.impl;

import com.company.inventory_management.dto.request.ProductInventorySearchRequest;
import com.company.inventory_management.dto.response.ProductInventoryResponse;
import com.company.inventory_management.entity.Inventory;
import com.company.inventory_management.mapper.ProductInventoryMapper;
import com.company.inventory_management.repository.InventoryRepository;
import com.company.inventory_management.service.ProductInventorySearchService;
import com.company.inventory_management.specification.InventorySpecification;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
@Slf4j
public class ProductInventorySearchServiceImpl
        implements ProductInventorySearchService {

    private final InventoryRepository inventoryRepository;

    private final ProductInventoryMapper productInventoryMapper;

    @Override
    public Page<ProductInventoryResponse> searchUsingSpecification(
            ProductInventorySearchRequest request) {

        log.info("Searching inventory using Specifications");

        Pageable pageable = createPageable(request);

        Specification<Inventory> specification =
                InventorySpecification.search(request);

        return inventoryRepository.findAll(specification, pageable)
                .map(productInventoryMapper::toResponse);
    }

    @Override
    public Page<ProductInventoryResponse> searchUsingJPQL(
            ProductInventorySearchRequest request) {

        throw new UnsupportedOperationException(
                "JPQL implementation pending");
    }

    @Override
    public Page<ProductInventoryResponse> searchUsingNativeQuery(
            ProductInventorySearchRequest request) {

        throw new UnsupportedOperationException(
                "Native Query implementation pending");
    }

    /**
     * Helper Methods
     */

    private Pageable createPageable(ProductInventorySearchRequest request) {

        String sortBy = request.getSortBy();

        if (sortBy == null || sortBy.isBlank()) {
            sortBy = "product.productName";
        } else {
            sortBy = switch (sortBy) {
                case "productName" -> "product.productName";
                case "productCode" -> "product.productCode";
                case "category" -> "product.category";
                case "brand" -> "product.brand";
                case "purchasePrice" -> "product.purchasePrice";
                case "sellingPrice" -> "product.sellingPrice";
                case "status" -> "product.status";

                case "warehouseName" -> "warehouse.warehouseName";
                case "warehouseCode" -> "warehouse.warehouseCode";

                case "quantity" -> "quantity";
                case "reservedQuantity" -> "reservedQuantity";

                default -> "product.productName";
            };
        }

        String direction =
                request.getDirection() == null
                        ? "ASC"
                        : request.getDirection();

        Sort sort = direction.equalsIgnoreCase("DESC")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();

        return PageRequest.of(
                request.getPage(),
                request.getSize(),
                sort);
    }
}