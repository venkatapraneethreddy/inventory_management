package com.company.inventory_management.exception;

public class DuplicateInventoryException
        extends RuntimeException {

    public DuplicateInventoryException(String message) {
        super(message);
    }
}
