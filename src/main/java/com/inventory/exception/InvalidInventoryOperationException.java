package com.inventory.exception;

/**
 * Custom exception for invalid inventory operations
 */
public class InvalidInventoryOperationException extends Exception {
    public InvalidInventoryOperationException(String message) {
        super(message);
    }

    public InvalidInventoryOperationException(String message, Throwable cause) {
        super(message, cause);
    }
}
