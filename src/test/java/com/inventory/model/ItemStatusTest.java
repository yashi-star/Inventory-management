package com.inventory.model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Comprehensive unit tests for ItemStatus enum.
 * Tests status determination, display names, and symbols.
 */
@DisplayName("ItemStatus Enum Tests")
public class ItemStatusTest {

    // ==================== Enum Value Tests ====================

    @Test
    @DisplayName("Should have all required enum values")
    public void testEnumValues() {
        ItemStatus[] values = ItemStatus.values();
        assertEquals(3, values.length, "Should have 3 enum values");
        
        assertNotNull(ItemStatus.IN_STOCK);
        assertNotNull(ItemStatus.LOW_STOCK);
        assertNotNull(ItemStatus.OUT_OF_STOCK);
    }

    @Test
    @DisplayName("Should correctly identify IN_STOCK")
    public void testInStockValue() {
        assertEquals("IN_STOCK", ItemStatus.IN_STOCK.toString());
    }

    @Test
    @DisplayName("Should correctly identify LOW_STOCK")
    public void testLowStockValue() {
        assertEquals("LOW_STOCK", ItemStatus.LOW_STOCK.toString());
    }

    @Test
    @DisplayName("Should correctly identify OUT_OF_STOCK")
    public void testOutOfStockValue() {
        assertEquals("OUT_OF_STOCK", ItemStatus.OUT_OF_STOCK.toString());
    }

    // ==================== Status Determination Tests ====================

    @Test
    @DisplayName("Should return IN_STOCK when quantity exceeds threshold")
    public void testGetStatusInStock() {
        ItemStatus status = ItemStatus.getStatus(10, 5);
        assertEquals(ItemStatus.IN_STOCK, status);
    }

    @Test
    @DisplayName("Should return LOW_STOCK when quantity equals threshold")
    public void testGetStatusLowStockEqual() {
        ItemStatus status = ItemStatus.getStatus(5, 5);
        assertEquals(ItemStatus.LOW_STOCK, status);
    }

    @Test
    @DisplayName("Should return LOW_STOCK when quantity is below threshold but above zero")
    public void testGetStatusLowStockBelowThreshold() {
        ItemStatus status = ItemStatus.getStatus(3, 5);
        assertEquals(ItemStatus.LOW_STOCK, status);
    }

    @Test
    @DisplayName("Should return OUT_OF_STOCK when quantity is zero")
    public void testGetStatusOutOfStock() {
        ItemStatus status = ItemStatus.getStatus(0, 5);
        assertEquals(ItemStatus.OUT_OF_STOCK, status);
    }

    // ==================== Parameterized Status Tests ====================

    @ParameterizedTest
    @CsvSource({
        "6, 5",    // quantity > threshold
        "10, 5",   // quantity >> threshold
        "100, 10", // large difference
        "11, 10"   // just above threshold
    })
    @DisplayName("Should return IN_STOCK for quantities above threshold")
    public void testGetStatusInStockVariations(int quantity, int threshold) {
        assertEquals(ItemStatus.IN_STOCK, ItemStatus.getStatus(quantity, threshold));
    }

    @ParameterizedTest
    @CsvSource({
        "5, 5",    // quantity == threshold
        "4, 5",    // quantity < threshold
        "1, 5",    // quantity way below threshold
        "3, 10",   // quantity significantly below threshold
        "1, 100"   // quantity much lower
    })
    @DisplayName("Should return LOW_STOCK for quantities at or below threshold")
    public void testGetStatusLowStockVariations(int quantity, int threshold) {
        ItemStatus status = ItemStatus.getStatus(quantity, threshold);
        assertEquals(ItemStatus.LOW_STOCK, status, 
                    String.format("Should be LOW_STOCK for qty=%d, threshold=%d", quantity, threshold));
    }

    @Test
    @DisplayName("Should return OUT_OF_STOCK for zero quantity regardless of threshold")
    public void testGetStatusOutOfStockWithVariousThresholds() {
        assertEquals(ItemStatus.OUT_OF_STOCK, ItemStatus.getStatus(0, 5));
        assertEquals(ItemStatus.OUT_OF_STOCK, ItemStatus.getStatus(0, 10));
        assertEquals(ItemStatus.OUT_OF_STOCK, ItemStatus.getStatus(0, 100));
        assertEquals(ItemStatus.OUT_OF_STOCK, ItemStatus.getStatus(0, 0));
    }

    // ==================== Display Name Tests ====================

    @Test
    @DisplayName("Should return readable display name for IN_STOCK")
    public void testGetDisplayNameInStock() {
        String displayName = ItemStatus.IN_STOCK.getDisplayName();
        assertEquals("In Stock", displayName);
        assertFalse(displayName.contains("_"), "Should not contain underscores");
    }

    @Test
    @DisplayName("Should return readable display name for LOW_STOCK")
    public void testGetDisplayNameLowStock() {
        String displayName = ItemStatus.LOW_STOCK.getDisplayName();
        assertEquals("Low Stock", displayName);
        assertFalse(displayName.contains("_"), "Should not contain underscores");
    }

    @Test
    @DisplayName("Should return readable display name for OUT_OF_STOCK")
    public void testGetDisplayNameOutOfStock() {
        String displayName = ItemStatus.OUT_OF_STOCK.getDisplayName();
        assertEquals("Out of Stock", displayName);
        assertFalse(displayName.contains("_"), "Should not contain underscores");
    }

    @Test
    @DisplayName("Display names should be formatted properly")
    public void testDisplayNamesFormatting() {
        for (ItemStatus status : ItemStatus.values()) {
            String displayName = status.getDisplayName();
            assertNotNull(displayName);
            assertFalse(displayName.isEmpty(), "Display name should not be empty");
            assertTrue(Character.isUpperCase(displayName.charAt(0)), "First character should be uppercase");
        }
    }

    // ==================== Symbol Tests ====================

    @Test
    @DisplayName("Should return check mark symbol for IN_STOCK")
    public void testGetSymbolInStock() {
        String symbol = ItemStatus.IN_STOCK.getSymbol();
        assertEquals("✓", symbol);
    }

    @Test
    @DisplayName("Should return warning symbol for LOW_STOCK")
    public void testGetSymbolLowStock() {
        String symbol = ItemStatus.LOW_STOCK.getSymbol();
        assertEquals("⚠", symbol);
    }

    @Test
    @DisplayName("Should return cross symbol for OUT_OF_STOCK")
    public void testGetSymbolOutOfStock() {
        String symbol = ItemStatus.OUT_OF_STOCK.getSymbol();
        assertEquals("✗", symbol);
    }

    @Test
    @DisplayName("All symbols should be non-empty")
    public void testSymbolsNotEmpty() {
        for (ItemStatus status : ItemStatus.values()) {
            String symbol = status.getSymbol();
            assertNotNull(symbol, "Symbol should not be null");
            assertFalse(symbol.isEmpty(), "Symbol should not be empty");
        }
    }

    @Test
    @DisplayName("All symbols should be unique")
    public void testSymbolsAreUnique() {
        String inStockSymbol = ItemStatus.IN_STOCK.getSymbol();
        String lowStockSymbol = ItemStatus.LOW_STOCK.getSymbol();
        String outOfStockSymbol = ItemStatus.OUT_OF_STOCK.getSymbol();
        
        assertNotEquals(inStockSymbol, lowStockSymbol);
        assertNotEquals(lowStockSymbol, outOfStockSymbol);
        assertNotEquals(inStockSymbol, outOfStockSymbol);
    }

    // ==================== Edge Cases ====================

    @Test
    @DisplayName("Should handle zero threshold")
    public void testGetStatusWithZeroThreshold() {
        // With threshold 0, any positive quantity is IN_STOCK
        assertEquals(ItemStatus.IN_STOCK, ItemStatus.getStatus(1, 0));
        assertEquals(ItemStatus.IN_STOCK, ItemStatus.getStatus(10, 0));
    }

    @Test
    @DisplayName("Should handle very large threshold")
    public void testGetStatusWithLargeThreshold() {
        int largeThreshold = 1000000;
        assertEquals(ItemStatus.LOW_STOCK, ItemStatus.getStatus(999999, largeThreshold));
        assertEquals(ItemStatus.IN_STOCK, ItemStatus.getStatus(1000001, largeThreshold));
    }

    @Test
    @DisplayName("Should handle equal quantity and threshold")
    public void testGetStatusEqualityBoundary() {
        for (int value = 1; value <= 100; value++) {
            assertEquals(ItemStatus.LOW_STOCK, ItemStatus.getStatus(value, value));
        }
    }

    @Test
    @DisplayName("Should handle quantity one above threshold")
    public void testGetStatusOneAboveThreshold() {
        ItemStatus status = ItemStatus.getStatus(11, 10);
        assertEquals(ItemStatus.IN_STOCK, status);
    }

    @Test
    @DisplayName("Should handle quantity one below threshold")
    public void testGetStatusOneBelowThreshold() {
        ItemStatus status = ItemStatus.getStatus(9, 10);
        assertEquals(ItemStatus.LOW_STOCK, status);
    }

    // ==================== Consistency Tests ====================

    @Test
    @DisplayName("Status determination should be consistent across calls")
    public void testStatusConsistency() {
        ItemStatus status1 = ItemStatus.getStatus(15, 5);
        ItemStatus status2 = ItemStatus.getStatus(15, 5);
        assertEquals(status1, status2);
    }

    @Test
    @DisplayName("Display names should be consistent")
    public void testDisplayNameConsistency() {
        String name1 = ItemStatus.IN_STOCK.getDisplayName();
        String name2 = ItemStatus.IN_STOCK.getDisplayName();
        assertEquals(name1, name2);
    }

    @Test
    @DisplayName("Symbols should be consistent")
    public void testSymbolConsistency() {
        String symbol1 = ItemStatus.IN_STOCK.getSymbol();
        String symbol2 = ItemStatus.IN_STOCK.getSymbol();
        assertEquals(symbol1, symbol2);
    }

    // ==================== Enum Operations ====================

    @Test
    @DisplayName("Should support valueOf operation")
    public void testValueOf() {
        assertEquals(ItemStatus.IN_STOCK, ItemStatus.valueOf("IN_STOCK"));
        assertEquals(ItemStatus.LOW_STOCK, ItemStatus.valueOf("LOW_STOCK"));
        assertEquals(ItemStatus.OUT_OF_STOCK, ItemStatus.valueOf("OUT_OF_STOCK"));
    }

    @Test
    @DisplayName("Should support ordinal operation")
    public void testOrdinal() {
        int inStockOrdinal = ItemStatus.IN_STOCK.ordinal();
        int lowStockOrdinal = ItemStatus.LOW_STOCK.ordinal();
        int outOfStockOrdinal = ItemStatus.OUT_OF_STOCK.ordinal();
        
        assertTrue(inStockOrdinal < lowStockOrdinal);
        assertTrue(lowStockOrdinal < outOfStockOrdinal);
    }

    // ==================== Boundary Conditions ====================

    @ParameterizedTest
    @CsvSource({
        "0, 0",
        "1, 0",
        "0, 1"
    })
    @DisplayName("Should handle zero values correctly")
    public void testZeroValuesInStatusDetermination(int quantity, int threshold) {
        ItemStatus status = ItemStatus.getStatus(quantity, threshold);
        assertNotNull(status, "Status should never be null");
    }
}
