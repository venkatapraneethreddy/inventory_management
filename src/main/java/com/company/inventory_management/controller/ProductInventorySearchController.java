package com.company.inventory_management.controller;

import com.company.inventory_management.dto.request.ProductInventorySearchRequest;
import com.company.inventory_management.dto.response.ApiResponse;
import com.company.inventory_management.dto.response.ProductInventoryResponse;
import com.company.inventory_management.service.ProductInventorySearchService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;
import com.company.inventory_management.enums.ProductStatus;
import java.math.BigDecimal;
import org.springframework.web.bind.annotation.RequestParam;

@RestController
@RequestMapping("/api/v1/search")
@RequiredArgsConstructor
public class ProductInventorySearchController {

    private final ProductInventorySearchService searchService;

    @GetMapping("/specification")
    public ApiResponse<Page<ProductInventoryResponse>> searchSpecification(

            @RequestParam(required = false) String productCode,

            @RequestParam(required = false) String productName,

            @RequestParam(required = false) String category,

            @RequestParam(required = false) String brand,

            @RequestParam(required = false) Long warehouseId,

            @RequestParam(required = false) ProductStatus status,

            @RequestParam(required = false) BigDecimal minPurchasePrice,

            @RequestParam(required = false) BigDecimal maxPurchasePrice,

            @RequestParam(required = false) BigDecimal minSellingPrice,

            @RequestParam(required = false) BigDecimal maxSellingPrice,

            @RequestParam(required = false) Integer minQuantity,

            @RequestParam(required = false) Integer maxQuantity,

            @RequestParam(defaultValue = "0") Integer page,

            @RequestParam(defaultValue = "10") Integer size,

            @RequestParam(defaultValue = "productName") String sortBy,

            @RequestParam(defaultValue = "ASC") String direction) {

        ProductInventorySearchRequest request =
                ProductInventorySearchRequest.builder()
                        .productCode(productCode)
                        .productName(productName)
                        .category(category)
                        .brand(brand)
                        .warehouseId(warehouseId)
                        .status(status)
                        .minPurchasePrice(minPurchasePrice)
                        .maxPurchasePrice(maxPurchasePrice)
                        .minSellingPrice(minSellingPrice)
                        .maxSellingPrice(maxSellingPrice)
                        .minQuantity(minQuantity)
                        .maxQuantity(maxQuantity)
                        .page(page)
                        .size(size)
                        .sortBy(sortBy)
                        .direction(direction)
                        .build();

        return ApiResponse.<Page<ProductInventoryResponse>>builder()
                .success(true)
                .message("Search completed successfully.")
                .data(searchService.searchUsingSpecification(request))
                .build();
    }

    @GetMapping("/jpql")
    public ApiResponse<Page<ProductInventoryResponse>> searchJPQL(
            ProductInventorySearchRequest request) {

        return ApiResponse.<Page<ProductInventoryResponse>>builder()
                .success(true)
                .message("Search completed successfully.")
                .data(searchService.searchUsingJPQL(request))
                .build();
    }

    @GetMapping("/native")
    public ApiResponse<Page<ProductInventoryResponse>> searchNative(
            ProductInventorySearchRequest request) {

        return ApiResponse.<Page<ProductInventoryResponse>>builder()
                .success(true)
                .message("Search completed successfully.")
                .data(searchService.searchUsingNativeQuery(request))
                .build();
    }
}