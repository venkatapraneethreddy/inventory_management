package com.company.inventory_management.specification;

import com.company.inventory_management.dto.request.ProductInventorySearchRequest;
import com.company.inventory_management.entity.Inventory;
import com.company.inventory_management.entity.Product;
import com.company.inventory_management.entity.Warehouse;
import jakarta.persistence.criteria.Join;
import org.springframework.data.jpa.domain.Specification;

import java.math.BigDecimal;

public class InventorySpecification {

    private InventorySpecification() {
    }

    public static Specification<Inventory> search(ProductInventorySearchRequest request) {

        return Specification.where(hasProductCode(request.getProductCode()))
                .and(hasProductName(request.getProductName()))
                .and(hasCategory(request.getCategory()))
                .and(hasBrand(request.getBrand()))
                .and(hasWarehouse(request.getWarehouseId()))
                .and(hasStatus(request.getStatus()))
                .and(minPurchasePrice(request.getMinPurchasePrice()))
                .and(maxPurchasePrice(request.getMaxPurchasePrice()))
                .and(minSellingPrice(request.getMinSellingPrice()))
                .and(maxSellingPrice(request.getMaxSellingPrice()))
                .and(minQuantity(request.getMinQuantity()))
                .and(maxQuantity(request.getMaxQuantity()));
    }

    public static Specification<Inventory> hasProductCode(String productCode) {

        return (root, query, cb) -> {

            if (productCode == null || productCode.isBlank()) {
                return cb.conjunction();
            }

            Join<Inventory, Product> product = root.join("product");

            return cb.like(
                    cb.lower(product.get("productCode")),
                    "%" + productCode.toLowerCase() + "%");
        };
    }

    public static Specification<Inventory> hasProductName(String productName) {

        return (root, query, cb) -> {

            if (productName == null || productName.isBlank()) {
                return cb.conjunction();
            }

            Join<Inventory, Product> product = root.join("product");

            return cb.like(
                    cb.lower(product.get("productName")),
                    "%" + productName.toLowerCase() + "%");
        };
    }

    public static Specification<Inventory> hasCategory(String category) {

        return (root, query, cb) -> {

            if (category == null || category.isBlank()) {
                return cb.conjunction();
            }

            return cb.equal(
                    cb.lower(root.join("product").get("category")),
                    category.toLowerCase());
        };
    }

    public static Specification<Inventory> hasBrand(String brand) {

        return (root, query, cb) -> {

            if (brand == null || brand.isBlank()) {
                return cb.conjunction();
            }

            return cb.equal(
                    cb.lower(root.join("product").get("brand")),
                    brand.toLowerCase());
        };
    }

    public static Specification<Inventory> hasWarehouse(Long warehouseId) {

        return (root, query, cb) -> {

            if (warehouseId == null) {
                return cb.conjunction();
            }

            return cb.equal(
                    root.join("warehouse").get("id"),
                    warehouseId);
        };
    }

    public static Specification<Inventory> hasStatus(Enum<?> status) {

        return (root, query, cb) -> {

            if (status == null) {
                return cb.conjunction();
            }

            return cb.equal(
                    root.join("product").get("status"),
                    status);
        };
    }

    public static Specification<Inventory> minPurchasePrice(BigDecimal price) {

        return (root, query, cb) -> {

            if (price == null) {
                return cb.conjunction();
            }

            return cb.greaterThanOrEqualTo(
                    root.join("product").get("purchasePrice"),
                    price);
        };
    }

    public static Specification<Inventory> maxPurchasePrice(BigDecimal price) {

        return (root, query, cb) -> {

            if (price == null) {
                return cb.conjunction();
            }

            return cb.lessThanOrEqualTo(
                    root.join("product").get("purchasePrice"),
                    price);
        };
    }

    public static Specification<Inventory> minSellingPrice(BigDecimal price) {

        return (root, query, cb) -> {

            if (price == null) {
                return cb.conjunction();
            }

            return cb.greaterThanOrEqualTo(
                    root.join("product").get("sellingPrice"),
                    price);
        };
    }

    public static Specification<Inventory> maxSellingPrice(BigDecimal price) {

        return (root, query, cb) -> {

            if (price == null) {
                return cb.conjunction();
            }

            return cb.lessThanOrEqualTo(
                    root.join("product").get("sellingPrice"),
                    price);
        };
    }

    public static Specification<Inventory> minQuantity(Integer quantity) {

        return (root, query, cb) -> {

            if (quantity == null) {
                return cb.conjunction();
            }

            return cb.greaterThanOrEqualTo(
                    root.get("quantity"),
                    quantity);
        };
    }

    public static Specification<Inventory> maxQuantity(Integer quantity) {

        return (root, query, cb) -> {

            if (quantity == null) {
                return cb.conjunction();
            }

            return cb.lessThanOrEqualTo(
                    root.get("quantity"),
                    quantity);
        };
    }
}