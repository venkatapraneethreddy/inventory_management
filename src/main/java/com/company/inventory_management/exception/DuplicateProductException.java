package com.company.inventory_management.exception;

public class DuplicateProductException extends RuntimeException {
    public DuplicateProductException(String productCodeExists) {
    }
}
