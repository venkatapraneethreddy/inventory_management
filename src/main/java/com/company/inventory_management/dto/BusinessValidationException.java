package com.company.inventory_management.dto;

public class BusinessValidationException extends RuntimeException {
    public BusinessValidationException(String message) {

        super(message);
    }
}
