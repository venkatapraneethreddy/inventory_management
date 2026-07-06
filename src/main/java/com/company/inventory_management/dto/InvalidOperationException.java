package com.company.inventory_management.dto;

public class InvalidOperationException extends RuntimeException {
    public InvalidOperationException(String message) {

        super(message);
    }
}
