package com.company.inventory_management.service.internal;

import com.company.inventory_management.constants.ErrorMessages;
import com.company.inventory_management.entity.Product;
import com.company.inventory_management.exception.ResourceNotFoundException;
import com.company.inventory_management.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProductLookupService {

    private final ProductRepository productRepository;

    public Product getProduct(Long id) {

        return productRepository
                .findByIdAndIsDeletedFalse(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                ErrorMessages.PRODUCT_NOT_FOUND));
    }

}