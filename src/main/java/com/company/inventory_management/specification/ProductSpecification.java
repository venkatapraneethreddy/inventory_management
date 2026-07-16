package com.company.inventory_management.specification;

import com.company.inventory_management.entity.Product;
import com.company.inventory_management.enums.ProductStatus;
import org.springframework.data.jpa.domain.Specification;

import java.math.BigDecimal;

public class ProductSpecification {

    private ProductSpecification() {
    }

    public static Specification<Product> hasProductName(String productName) {
        return (root, query, cb) ->
                productName == null || productName.isBlank()
                        ? null
                        : cb.like(
                        cb.lower(root.get("productName")),
                        "%" + productName.toLowerCase() + "%");
    }

    public static Specification<Product> hasCategory(String category) {
        return (root, query, cb) ->
                category == null || category.isBlank()
                        ? null
                        : cb.equal(
                        cb.lower(root.get("category")),
                        category.toLowerCase());
    }

    public static Specification<Product> hasBrand(String brand) {
        return (root, query, cb) ->
                brand == null || brand.isBlank()
                        ? null
                        : cb.equal(
                        cb.lower(root.get("brand")),
                        brand.toLowerCase());
    }

    public static Specification<Product> hasStatus(ProductStatus status) {
        return (root, query, cb) ->
                status == null
                        ? null
                        : cb.equal(root.get("status"), status);
    }

    public static Specification<Product> hasWarehouse(String warehouse) {
        return (root, query, cb) ->
                warehouse == null || warehouse.isBlank()
                        ? null
                        : cb.equal(
                        cb.lower(root.get("warehouseLocation")),
                        warehouse.toLowerCase());
    }

    public static Specification<Product> minPrice(BigDecimal minPrice) {
        return (root, query, cb) ->
                minPrice == null
                        ? null
                        : cb.greaterThanOrEqualTo(
                        root.get("sellingPrice"),
                        minPrice);
    }

    public static Specification<Product> maxPrice(BigDecimal maxPrice) {
        return (root, query, cb) ->
                maxPrice == null
                        ? null
                        : cb.lessThanOrEqualTo(
                        root.get("sellingPrice"),
                        maxPrice);
    }

    public static Specification<Product> minQuantity(Integer minQuantity) {
        return (root, query, cb) ->
                minQuantity == null
                        ? null
                        : cb.greaterThanOrEqualTo(
                        root.get("availableQuantity"),
                        minQuantity);
    }

    public static Specification<Product> maxQuantity(Integer maxQuantity) {
        return (root, query, cb) ->
                maxQuantity == null
                        ? null
                        : cb.lessThanOrEqualTo(
                        root.get("availableQuantity"),
                        maxQuantity);
    }

    public static Specification<Product> isNotDeleted() {
        return (root, query, cb) ->
                cb.isFalse(root.get("isDeleted"));
    }
}