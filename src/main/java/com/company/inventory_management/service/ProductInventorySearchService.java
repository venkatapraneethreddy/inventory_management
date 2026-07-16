package com.company.inventory_management.service;

import com.company.inventory_management.dto.request.ProductInventorySearchRequest;
import com.company.inventory_management.dto.response.ProductInventoryResponse;
import org.springframework.data.domain.Page;

public interface ProductInventorySearchService {

    Page<ProductInventoryResponse> searchUsingSpecification(
            ProductInventorySearchRequest request);

    Page<ProductInventoryResponse> searchUsingJPQL(
            ProductInventorySearchRequest request);

    Page<ProductInventoryResponse> searchUsingNativeQuery(
            ProductInventorySearchRequest request);
}