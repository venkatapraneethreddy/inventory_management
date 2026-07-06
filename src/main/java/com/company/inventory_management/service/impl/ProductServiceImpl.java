package com.company.inventory_management.service.impl;

import com.company.inventory_management.constants.ErrorMessages;
import com.company.inventory_management.dto.request.CreateProductRequest;
import com.company.inventory_management.dto.request.ProductSearchRequest;
import com.company.inventory_management.dto.request.UpdateInventoryRequest;
import com.company.inventory_management.dto.request.UpdateProductRequest;
import com.company.inventory_management.dto.request.UpdateStatusRequest;
import com.company.inventory_management.dto.response.ProductResponse;
import com.company.inventory_management.entity.Product;
import com.company.inventory_management.enums.ProductStatus;
import com.company.inventory_management.exception.BusinessValidationException;
import com.company.inventory_management.exception.DuplicateProductException;
import com.company.inventory_management.exception.InvalidOperationException;
import com.company.inventory_management.exception.ResourceNotFoundException;
import com.company.inventory_management.mapper.ProductMapper;
import com.company.inventory_management.repository.ProductRepository;
import com.company.inventory_management.service.ProductService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
@Slf4j
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final ProductMapper productMapper;

    @Override
    public ProductResponse createProduct(CreateProductRequest request) {

        log.info("Creating product with code : {}", request.getProductCode());

        if (productRepository.existsByProductCode(request.getProductCode())) {
            throw new DuplicateProductException(ErrorMessages.PRODUCT_CODE_EXISTS);
        }

        validatePrices(request.getPurchasePrice(), request.getSellingPrice());

        Product product = productMapper.toEntity(request);

        product.setStatus(determineStatus(product.getAvailableQuantity()));

        Product savedProduct = productRepository.save(product);

        log.info("Product created successfully with id : {}", savedProduct.getId());

        return productMapper.toResponse(savedProduct);
    }

    @Override
    @Transactional(readOnly = true)
    public ProductResponse getProduct(Long id) {

        log.info("Fetching product : {}", id);

        Product product = getProductEntity(id);

        return productMapper.toResponse(product);
    }

    @Override
    public ProductResponse updateProduct(Long id,
                                         UpdateProductRequest request) {

        log.info("Updating product : {}", id);

        Product product = getProductEntity(id);

        validatePrices(request.getPurchasePrice(), request.getSellingPrice());

        productMapper.updateEntity(request, product);

        product.setStatus(determineStatus(product.getAvailableQuantity()));

        Product updatedProduct = productRepository.save(product);

        log.info("Product updated successfully : {}", id);

        return productMapper.toResponse(updatedProduct);
    }

    @Override
    public ProductResponse updateInventory(Long id,
                                           UpdateInventoryRequest request) {

        log.info("Updating inventory for product : {}", id);

        Product product = getProductEntity(id);

        product.setAvailableQuantity(request.getAvailableQuantity());

        product.setStatus(determineStatus(request.getAvailableQuantity()));

        Product updatedProduct = productRepository.save(product);

        log.info("Inventory updated successfully : {}", id);

        return productMapper.toResponse(updatedProduct);
    }

    @Override
    public ProductResponse updateStatus(Long id,
                                        UpdateStatusRequest request) {

        log.info("Updating status for product : {}", id);

        Product product = getProductEntity(id);

        if (request.getStatus() == ProductStatus.OUT_OF_STOCK) {
            throw new InvalidOperationException(
                    ErrorMessages.INVALID_STATUS_UPDATE);
        }

        product.setStatus(request.getStatus());

        Product updatedProduct = productRepository.save(product);

        log.info("Status updated successfully : {}", id);

        return productMapper.toResponse(updatedProduct);
    }

    @Override
    public void deleteProduct(Long id) {

        log.info("Deleting product : {}", id);

        Product product = getProductEntity(id);

        product.setIsDeleted(true);
        product.setStatus(ProductStatus.INACTIVE);

        productRepository.save(product);

        log.info("Product deleted successfully : {}", id);
    }

    /**
     * Will implement later using Specifications.
     */
    @Override
    public Page<ProductResponse> searchProducts(ProductSearchRequest request) {
        throw new UnsupportedOperationException("Search implementation pending");
    }

    /**
     * Helper Methods
     */

    private Product getProductEntity(Long id) {

        return productRepository.findByIdAndIsDeletedFalse(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                ErrorMessages.PRODUCT_NOT_FOUND));
    }

    private void validatePrices(java.math.BigDecimal purchasePrice,
                                java.math.BigDecimal sellingPrice) {

        if (sellingPrice.compareTo(purchasePrice) < 0) {

            throw new BusinessValidationException(
                    ErrorMessages.INVALID_SELLING_PRICE);
        }
    }

    private ProductStatus determineStatus(Integer quantity) {

        return quantity == 0
                ? ProductStatus.OUT_OF_STOCK
                : ProductStatus.ACTIVE;
    }
}