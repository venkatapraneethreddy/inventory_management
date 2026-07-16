package com.company.inventory_management.constants;

public final class ErrorMessages {

    private ErrorMessages() {
    }

    public static final String PRODUCT_NOT_FOUND =
            "Product not found.";

    public static final String PRODUCT_CODE_EXISTS =
            "Product code already exists.";

    public static final String INVALID_SELLING_PRICE =
            "Selling price cannot be less than purchase price.";

    public static final String INVALID_STATUS_UPDATE =
            "OUT_OF_STOCK status cannot be assigned manually.";

    public static final String WAREHOUSE_NOT_FOUND =
            "Warehouse not found.";

    public static final String WAREHOUSE_CODE_EXISTS =
            "Warehouse code already exists.";

    public static final String DUPLICATE_WAREHOUSE =
            "Duplicate warehouse found in request.";

    public static final String INVENTORY_NOT_FOUND =
            "Inventory not found.";

    public static final String INVENTORY_ALREADY_EXISTS =
            "Inventory already exists for this product and warehouse.";
}