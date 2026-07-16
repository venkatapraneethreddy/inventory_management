package com.company.inventory_management.mapper;

import com.company.inventory_management.dto.request.CreateProductRequest;
import com.company.inventory_management.dto.request.UpdateProductRequest;
import com.company.inventory_management.dto.response.InventoryResponse;
import com.company.inventory_management.dto.response.ProductResponse;
import com.company.inventory_management.entity.Product;
import com.company.inventory_management.enums.ProductStatus;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ProductMapper {

    public Product toEntity(CreateProductRequest request) {

        if (request == null) {
            return null;
        }

        return Product.builder()
                .productCode(request.getProductCode())
                .productName(request.getProductName())
                .category(request.getCategory())
                .brand(request.getBrand())
                .description(request.getDescription())
                .purchasePrice(request.getPurchasePrice())
                .sellingPrice(request.getSellingPrice())
                .status(ProductStatus.ACTIVE)
                .build();
    }

    public void updateEntity(UpdateProductRequest request,
                             Product product) {

        if (request == null || product == null) {
            return;
        }

        product.setProductName(request.getProductName());
        product.setCategory(request.getCategory());
        product.setBrand(request.getBrand());
        product.setDescription(request.getDescription());
        product.setPurchasePrice(request.getPurchasePrice());
        product.setSellingPrice(request.getSellingPrice());
    }

    public ProductResponse toResponse(Product product) {

        if (product == null) {
            return null;
        }

        return ProductResponse.builder()
                .id(product.getId())
                .productCode(product.getProductCode())
                .productName(product.getProductName())
                .category(product.getCategory())
                .brand(product.getBrand())
                .description(product.getDescription())
                .purchasePrice(product.getPurchasePrice())
                .sellingPrice(product.getSellingPrice())
                .status(product.getStatus())
                .createdDate(product.getCreatedDate())
                .lastModifiedDate(product.getLastModifiedDate())
                .build();
    }
}