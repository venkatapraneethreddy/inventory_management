package com.company.inventory_management.service;

import com.company.inventory_management.dto.request.CreateProductRequest;
import com.company.inventory_management.dto.request.ProductSearchRequest;
import com.company.inventory_management.dto.request.UpdateProductRequest;
import com.company.inventory_management.dto.request.UpdateStatusRequest;
import com.company.inventory_management.dto.response.ProductResponse;
import org.springframework.data.domain.Page;

public interface ProductService {

    ProductResponse createProduct(CreateProductRequest request);

    ProductResponse getProduct(Long id);

    ProductResponse updateProduct(Long id,
                                  UpdateProductRequest request);

    ProductResponse updateStatus(Long id,
                                 UpdateStatusRequest request);

    void deleteProduct(Long id);

    Page<ProductResponse> searchProducts(ProductSearchRequest request);

    Page<ProductResponse> searchProductsJPQL(ProductSearchRequest request);

    Page<ProductResponse> searchProductsNative(ProductSearchRequest request);
}