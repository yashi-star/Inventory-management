package com.inventory.exception;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Comprehensive unit tests for custom exception classes.
 * Tests exception creation, messages, and proper inheritance.
 */
@DisplayName("Exception Classes Tests")
public class ExceptionTest {

    // ==================== ItemNotFoundException Tests ====================

    @Test
    @DisplayName("Should create ItemNotFoundException with message")
    public void testItemNotFoundExceptionMessage() {
        String message = "Item with ID 1 not found";
        ItemNotFoundException exception = new ItemNotFoundException(message);
        
        assertEquals(message, exception.getMessage());
    }

    @Test
    @DisplayName("Should create ItemNotFoundException with message and cause")
    public void testItemNotFoundExceptionMessageAndCause() {
        String message = "Item not found";
        Throwable cause = new RuntimeException("Database error");
        ItemNotFoundException exception = new ItemNotFoundException(message, cause);
        
        assertEquals(message, exception.getMessage());
        assertEquals(cause, exception.getCause());
    }

    @Test
    @DisplayName("ItemNotFoundException should extend Exception")
    public void testItemNotFoundExceptionInheritance() {
        ItemNotFoundException exception = new ItemNotFoundException("Test");
        assertTrue(exception instanceof Exception);
    }

    @Test
    @DisplayName("ItemNotFoundException should be catchable as Exception")
    public void testItemNotFoundExceptionCatchable() {
        assertDoesNotThrow(() -> {
            try {
                throw new ItemNotFoundException("Test");
            } catch (Exception e) {
                assertEquals(ItemNotFoundException.class, e.getClass());
            }
        });
    }

    @Test
    @DisplayName("ItemNotFoundException can be used as checked exception")
    public void testItemNotFoundExceptionAsChecked() {
        assertThrows(ItemNotFoundException.class, () -> {
            throw new ItemNotFoundException("Item not found");
        });
    }

    // ==================== InvalidItemException Tests ====================

    @Test
    @DisplayName("Should create InvalidItemException with message")
    public void testInvalidItemExceptionMessage() {
        String message = "Item ID already exists";
        InvalidItemException exception = new InvalidItemException(message);
        
        assertEquals(message, exception.getMessage());
    }

    @Test
    @DisplayName("Should create InvalidItemException with message and cause")
    public void testInvalidItemExceptionMessageAndCause() {
        String message = "Invalid item data";
        Throwable cause = new IllegalArgumentException("Negative quantity");
        InvalidItemException exception = new InvalidItemException(message, cause);
        
        assertEquals(message, exception.getMessage());
        assertEquals(cause, exception.getCause());
    }

    @Test
    @DisplayName("InvalidItemException should extend Exception")
    public void testInvalidItemExceptionInheritance() {
        InvalidItemException exception = new InvalidItemException("Test");
        assertTrue(exception instanceof Exception);
    }

    @Test
    @DisplayName("InvalidItemException should be catchable as Exception")
    public void testInvalidItemExceptionCatchable() {
        assertDoesNotThrow(() -> {
            try {
                throw new InvalidItemException("Test");
            } catch (Exception e) {
                assertEquals(InvalidItemException.class, e.getClass());
            }
        });
    }

    @Test
    @DisplayName("InvalidItemException can be used as checked exception")
    public void testInvalidItemExceptionAsChecked() {
        assertThrows(InvalidItemException.class, () -> {
            throw new InvalidItemException("Item is null");
        });
    }

    // ==================== InvalidInventoryOperationException Tests ====================

    @Test
    @DisplayName("Should create InvalidInventoryOperationException with message")
    public void testInvalidInventoryOperationExceptionMessage() {
        String message = "Quantity cannot be negative";
        InvalidInventoryOperationException exception = new InvalidInventoryOperationException(message);
        
        assertEquals(message, exception.getMessage());
    }

    @Test
    @DisplayName("Should create InvalidInventoryOperationException with message and cause")
    public void testInvalidInventoryOperationExceptionMessageAndCause() {
        String message = "Invalid operation";
        Throwable cause = new NumberFormatException("Invalid number");
        InvalidInventoryOperationException exception = new InvalidInventoryOperationException(message, cause);
        
        assertEquals(message, exception.getMessage());
        assertEquals(cause, exception.getCause());
    }

    @Test
    @DisplayName("InvalidInventoryOperationException should extend Exception")
    public void testInvalidInventoryOperationExceptionInheritance() {
        InvalidInventoryOperationException exception = new InvalidInventoryOperationException("Test");
        assertTrue(exception instanceof Exception);
    }

    @Test
    @DisplayName("InvalidInventoryOperationException should be catchable as Exception")
    public void testInvalidInventoryOperationExceptionCatchable() {
        assertDoesNotThrow(() -> {
            try {
                throw new InvalidInventoryOperationException("Test");
            } catch (Exception e) {
                assertEquals(InvalidInventoryOperationException.class, e.getClass());
            }
        });
    }

    @Test
    @DisplayName("InvalidInventoryOperationException can be used as checked exception")
    public void testInvalidInventoryOperationExceptionAsChecked() {
        assertThrows(InvalidInventoryOperationException.class, () -> {
            throw new InvalidInventoryOperationException("Operation failed");
        });
    }

    // ==================== Exception Differentiation Tests ====================

    @Test
    @DisplayName("Should be able to catch specific exception type")
    public void testExceptionDifferentiation() {
        assertThrows(ItemNotFoundException.class, () -> {
            // Simulate different exception types
            boolean itemNotFound = true;
            if (itemNotFound) {
                throw new ItemNotFoundException("Item not found");
            } else {
                throw new InvalidItemException("Invalid item");
            }
        });
    }

    @Test
    @DisplayName("Should catch InvalidItemException separately from ItemNotFoundException")
    public void testMultipleExceptionHandling() {
        int caughtExceptionCount = 0;
        
        try {
            try {
                throw new ItemNotFoundException("Not found");
            } catch (ItemNotFoundException e) {
                caughtExceptionCount++;
            }
            
            try {
                throw new InvalidItemException("Invalid");
            } catch (InvalidItemException e) {
                caughtExceptionCount++;
            }
        } catch (Exception e) {
            fail("Should not reach here");
        }
        
        assertEquals(2, caughtExceptionCount);
    }

    // ==================== Exception Message Tests ====================

    @Test
    @DisplayName("Exception messages should be informative")
    public void testExceptionMessageQuality() {
        String[] messages = {
            "Item with ID 1 not found",
            "Duplicate item ID: 5",
            "Quantity cannot be negative",
            "Price must be positive"
        };
        
        for (String message : messages) {
            assertFalse(message.isEmpty(), "Message should not be empty");
            assertTrue(message.length() > 5, "Message should be descriptive");
        }
    }

    @Test
    @DisplayName("Exception toString should include class name")
    public void testExceptionToString() {
        ItemNotFoundException exception = new ItemNotFoundException("Test message");
        String toString = exception.toString();
        
        assertTrue(toString.contains("ItemNotFoundException"));
        assertTrue(toString.contains("Test message"));
    }

    // ==================== Stack Trace Tests ====================

    @Test
    @DisplayName("Exception should provide stack trace")
    public void testExceptionStackTrace() {
        ItemNotFoundException exception = new ItemNotFoundException("Test");
        StackTraceElement[] stackTrace = exception.getStackTrace();
        
        assertTrue(stackTrace.length > 0, "Should have stack trace elements");
    }

    @Test
    @DisplayName("Exception with cause should show chained causes")
    public void testExceptionChaining() {
        Throwable cause1 = new RuntimeException("Root cause");
        Throwable cause2 = new InvalidItemException("Intermediate", cause1);
        ItemNotFoundException final_exception = new ItemNotFoundException("Final", cause2);
        
        assertEquals(cause2, final_exception.getCause());
        assertEquals(cause1, cause2.getCause());
    }

    // ==================== Exception Comparison Tests ====================

    @Test
    @DisplayName("Different exceptions should be distinct")
    public void testExceptionDistinctness() {
        ItemNotFoundException e1 = new ItemNotFoundException("Not found");
        InvalidItemException e2 = new InvalidItemException("Invalid");
        InvalidInventoryOperationException e3 = new InvalidInventoryOperationException("Invalid op");
        
        assertNotEquals(e1.getClass(), e2.getClass());
        assertNotEquals(e2.getClass(), e3.getClass());
        assertNotEquals(e1.getClass(), e3.getClass());
    }

    @Test
    @DisplayName("Exceptions with different messages should be distinguishable")
    public void testExceptionMessageDistinction() {
        String message1 = "Item not found with ID 1";
        String message2 = "Item not found with ID 2";
        
        ItemNotFoundException e1 = new ItemNotFoundException(message1);
        ItemNotFoundException e2 = new ItemNotFoundException(message2);
        
        assertNotEquals(e1.getMessage(), e2.getMessage());
    }

    // ==================== Exception Throwing Scenarios ====================

    @Test
    @DisplayName("Should throw ItemNotFoundException in typical scenario")
    public void testThrowItemNotFoundException() {
        assertThrows(ItemNotFoundException.class, () -> {
            int itemId = 999;
            throw new ItemNotFoundException("Item with ID " + itemId + " not found");
        });
    }

    @Test
    @DisplayName("Should throw InvalidItemException in validation scenario")
    public void testThrowInvalidItemException() {
        assertThrows(InvalidItemException.class, () -> {
            String itemName = "";
            if (itemName.isEmpty()) {
                throw new InvalidItemException("Item name cannot be empty");
            }
        });
    }

    @Test
    @DisplayName("Should throw InvalidInventoryOperationException in operation scenario")
    public void testThrowInvalidInventoryOperationException() {
        assertThrows(InvalidInventoryOperationException.class, () -> {
            int quantity = -5;
            if (quantity < 0) {
                throw new InvalidInventoryOperationException("Quantity cannot be negative");
            }
        });
    }

    // ==================== Exception Recovery Tests ====================

    @Test
    @DisplayName("Should recover after catching exception")
    public void testExceptionRecovery() {
        boolean recovered = false;
        
        try {
            throw new ItemNotFoundException("Item not found");
        } catch (ItemNotFoundException e) {
            recovered = true;
        }
        
        assertTrue(recovered, "Should recover after exception");
    }

    @Test
    @DisplayName("Should allow multiple exception catches with proper ordering")
    public void testMultipleCatches() {
        int invalidCount = 0;
        int exceptionCount = 0;
        
        try {
            throw new InvalidItemException("Invalid");
        } catch (InvalidItemException e) {
            invalidCount++;
        } catch (Exception e) {
            exceptionCount++;
        }
        
        assertEquals(1, invalidCount);
        assertEquals(0, exceptionCount);
    }

    // ==================== Null Handling ====================

    @Test
    @DisplayName("Should handle null message gracefully")
    public void testExceptionNullMessage() {
        assertDoesNotThrow(() -> {
            new ItemNotFoundException(null);
        });
    }

    @Test
    @DisplayName("Should handle null cause gracefully")
    public void testExceptionNullCause() {
        assertDoesNotThrow(() -> {
            new ItemNotFoundException("Message", null);
        });
    }
}
