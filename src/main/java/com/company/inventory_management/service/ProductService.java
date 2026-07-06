package com.company.inventory_management.service;

import com.company.inventory_management.dto.request.*;
import com.company.inventory_management.dto.response.ProductResponse;
import org.springframework.data.domain.Page;

public interface ProductService {

    ProductResponse createProduct(CreateProductRequest request);

    ProductResponse getProduct(Long id);

    ProductResponse updateProduct(Long id,
                                  UpdateProductRequest request);

    ProductResponse updateInventory(Long id,
                                    UpdateInventoryRequest request);

    ProductResponse updateStatus(Long id,
                                 UpdateStatusRequest request);

    void deleteProduct(Long id);

    Page<ProductResponse> searchProducts(ProductSearchRequest request);
}
