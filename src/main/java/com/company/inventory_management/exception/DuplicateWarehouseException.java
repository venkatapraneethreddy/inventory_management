package com.company.inventory_management.exception;

public class DuplicateWarehouseException extends RuntimeException {

    public DuplicateWarehouseException(String message) {
        super(message);
    }
}