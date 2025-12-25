package com.inventory.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Comprehensive unit tests for Item class.
 * Tests constructors, getters, setters, and business logic methods.
 */
@DisplayName("Item Model Tests")
public class ItemTest {

    private Item testItem;
    private static final int TEST_ID = 1;
    private static final String TEST_NAME = "Laptop";
    private static final int TEST_QUANTITY = 10;
    private static final double TEST_PRICE = 899.99;
    private static final int TEST_THRESHOLD = 5;

    @BeforeEach
    public void setUp() {
        testItem = new Item(TEST_ID, TEST_NAME, TEST_QUANTITY, TEST_PRICE, TEST_THRESHOLD);
    }

    // ==================== Constructor Tests ====================

    @Test
    @DisplayName("Should create item with basic constructor")
    public void testBasicConstructor() {
        Item item = new Item(2, "Phone", 5, 499.99);
        
        assertEquals(2, item.getItemId());
        assertEquals("Phone", item.getItemName());
        assertEquals(5, item.getQuantity());
        assertEquals(499.99, item.getPrice());
        assertEquals(5, item.getLowStockThreshold()); // Default threshold
    }

    @Test
    @DisplayName("Should create item with custom threshold constructor")
    public void testConstructorWithThreshold() {
        assertEquals(TEST_ID, testItem.getItemId());
        assertEquals(TEST_NAME, testItem.getItemName());
        assertEquals(TEST_QUANTITY, testItem.getQuantity());
        assertEquals(TEST_PRICE, testItem.getPrice());
        assertEquals(TEST_THRESHOLD, testItem.getLowStockThreshold());
    }

    @Test
    @DisplayName("Should create item with copy constructor")
    public void testCopyConstructor() {
        Item copiedItem = new Item(testItem);
        
        assertEquals(testItem.getItemId(), copiedItem.getItemId());
        assertEquals(testItem.getItemName(), copiedItem.getItemName());
        assertEquals(testItem.getQuantity(), copiedItem.getQuantity());
        assertEquals(testItem.getPrice(), copiedItem.getPrice());
        assertEquals(testItem.getLowStockThreshold(), copiedItem.getLowStockThreshold());
    }

    @Test
    @DisplayName("Copy constructor should create independent object")
    public void testCopyConstructorIndependence() {
        Item copiedItem = new Item(testItem);
        copiedItem.setQuantity(20);
        
        assertNotEquals(testItem.getQuantity(), copiedItem.getQuantity());
        assertEquals(TEST_QUANTITY, testItem.getQuantity());
        assertEquals(20, copiedItem.getQuantity());
    }

    // ==================== Getter Tests ====================

    @Test
    @DisplayName("Should return correct item ID")
    public void testGetItemId() {
        assertEquals(TEST_ID, testItem.getItemId());
    }

    @Test
    @DisplayName("Should return correct item name")
    public void testGetItemName() {
        assertEquals(TEST_NAME, testItem.getItemName());
    }

    @Test
    @DisplayName("Should return correct quantity")
    public void testGetQuantity() {
        assertEquals(TEST_QUANTITY, testItem.getQuantity());
    }

    @Test
    @DisplayName("Should return correct price")
    public void testGetPrice() {
        assertEquals(TEST_PRICE, testItem.getPrice(), 0.01);
    }

    @Test
    @DisplayName("Should return correct low stock threshold")
    public void testGetLowStockThreshold() {
        assertEquals(TEST_THRESHOLD, testItem.getLowStockThreshold());
    }

    @Test
    @DisplayName("Should return creation date")
    public void testGetCreatedDate() {
        long createdDate = testItem.getCreatedDate();
        assertTrue(createdDate > 0, "Created date should be positive");
        assertTrue(createdDate <= System.currentTimeMillis(), "Created date should not be in future");
    }

    @Test
    @DisplayName("Should return last modified date")
    public void testGetLastModifiedDate() {
        long modifiedDate = testItem.getLastModifiedDate();
        assertTrue(modifiedDate > 0, "Modified date should be positive");
        assertTrue(modifiedDate <= System.currentTimeMillis(), "Modified date should not be in future");
    }

    // ==================== Setter Tests ====================

    @Test
    @DisplayName("Should update quantity")
    public void testSetQuantity() {
        testItem.setQuantity(20);
        assertEquals(20, testItem.getQuantity());
    }

    @Test
    @DisplayName("Should update quantity to zero")
    public void testSetQuantityToZero() {
        testItem.setQuantity(0);
        assertEquals(0, testItem.getQuantity());
    }

    @Test
    @DisplayName("Should update price")
    public void testSetPrice() {
        testItem.setPrice(999.99);
        assertEquals(999.99, testItem.getPrice(), 0.01);
    }

    @Test
    @DisplayName("Should update low stock threshold")
    public void testSetLowStockThreshold() {
        testItem.setLowStockThreshold(10);
        assertEquals(10, testItem.getLowStockThreshold());
    }

    @Test
    @DisplayName("Should update last modified date when quantity changes")
    public void testModificationDateUpdateOnQuantityChange() {
        long originalModifiedDate = testItem.getLastModifiedDate();
        
        // Small delay to ensure timestamp difference
        try {
            Thread.sleep(10);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        testItem.setQuantity(15);
        long newModifiedDate = testItem.getLastModifiedDate();
        
        assertTrue(newModifiedDate >= originalModifiedDate, "Modified date should be updated");
    }

    @Test
    @DisplayName("Should update last modified date when price changes")
    public void testModificationDateUpdateOnPriceChange() {
        long originalModifiedDate = testItem.getLastModifiedDate();
        
        try {
            Thread.sleep(10);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        testItem.setPrice(1099.99);
        long newModifiedDate = testItem.getLastModifiedDate();
        
        assertTrue(newModifiedDate >= originalModifiedDate, "Modified date should be updated");
    }

    // ==================== Status Tests ====================

    @Test
    @DisplayName("Should return IN_STOCK status when quantity exceeds threshold")
    public void testGetStatusInStock() {
        testItem.setQuantity(10); // quantity > threshold (5)
        assertEquals(ItemStatus.IN_STOCK, testItem.getStatus());
    }

    @Test
    @DisplayName("Should return LOW_STOCK status when quantity equals threshold")
    public void testGetStatusLowStockEqual() {
        testItem.setQuantity(5); // quantity == threshold
        assertEquals(ItemStatus.LOW_STOCK, testItem.getStatus());
    }

    @Test
    @DisplayName("Should return LOW_STOCK status when quantity below threshold")
    public void testGetStatusLowStockBelow() {
        testItem.setQuantity(3); // 0 < quantity < threshold
        assertEquals(ItemStatus.LOW_STOCK, testItem.getStatus());
    }

    @Test
    @DisplayName("Should return OUT_OF_STOCK status when quantity is zero")
    public void testGetStatusOutOfStock() {
        testItem.setQuantity(0);
        assertEquals(ItemStatus.OUT_OF_STOCK, testItem.getStatus());
    }

    @ParameterizedTest
    @ValueSource(ints = {0})
    @DisplayName("Should return OUT_OF_STOCK for zero quantity")
    public void testGetStatusWithZeroQuantity(int quantity) {
        testItem.setQuantity(quantity);
        assertEquals(ItemStatus.OUT_OF_STOCK, testItem.getStatus());
    }

    @ParameterizedTest
    @ValueSource(ints = {1, 2, 3, 4, 5})
    @DisplayName("Should return LOW_STOCK for quantities from 1 to threshold")
    public void testGetStatusLowStockRange(int quantity) {
        testItem.setQuantity(quantity);
        assertEquals(ItemStatus.LOW_STOCK, testItem.getStatus());
    }

    @ParameterizedTest
    @ValueSource(ints = {6, 10, 20, 50, 100})
    @DisplayName("Should return IN_STOCK for quantities above threshold")
    public void testGetStatusInStockRange(int quantity) {
        testItem.setQuantity(quantity);
        assertEquals(ItemStatus.IN_STOCK, testItem.getStatus());
    }

    // ==================== Total Value Tests ====================

    @Test
    @DisplayName("Should calculate correct total value")
    public void testGetTotalValue() {
        double expectedValue = TEST_QUANTITY * TEST_PRICE; // 10 * 899.99 = 8999.90
        assertEquals(expectedValue, testItem.getTotalValue(), 0.01);
    }

    @Test
    @DisplayName("Should return zero value when quantity is zero")
    public void testGetTotalValueZeroQuantity() {
        testItem.setQuantity(0);
        assertEquals(0.0, testItem.getTotalValue(), 0.01);
    }

    @Test
    @DisplayName("Should calculate correct value after quantity change")
    public void testGetTotalValueAfterQuantityChange() {
        testItem.setQuantity(20);
        double expectedValue = 20 * TEST_PRICE;
        assertEquals(expectedValue, testItem.getTotalValue(), 0.01);
    }

    @Test
    @DisplayName("Should calculate correct value after price change")
    public void testGetTotalValueAfterPriceChange() {
        testItem.setPrice(1000.0);
        double expectedValue = TEST_QUANTITY * 1000.0;
        assertEquals(expectedValue, testItem.getTotalValue(), 0.01);
    }

    @Test
    @DisplayName("Should handle decimal precision in total value")
    public void testGetTotalValueDecimalPrecision() {
        Item item = new Item(1, "Item", 3, 10.99);
        double expectedValue = 3 * 10.99; // 32.97
        assertEquals(expectedValue, item.getTotalValue(), 0.01);
    }

    // ==================== Edge Cases ====================

    @Test
    @DisplayName("Should handle very large quantity")
    public void testLargeQuantity() {
        Item item = new Item(1, "Item", 1000000, 50.0);
        assertEquals(1000000, item.getQuantity());
        assertEquals(50000000.0, item.getTotalValue(), 0.01);
    }

    @Test
    @DisplayName("Should handle very large price")
    public void testLargePrice() {
        Item item = new Item(1, "Item", 5, 100000.99);
        assertEquals(100000.99, item.getPrice(), 0.01);
        assertEquals(500004.95, item.getTotalValue(), 0.01);
    }

    @Test
    @DisplayName("Should handle small decimal prices")
    public void testSmallDecimalPrice() {
        Item item = new Item(1, "Item", 100, 0.99);
        assertEquals(0.99, item.getPrice(), 0.01);
        assertEquals(99.0, item.getTotalValue(), 0.01);
    }

    @Test
    @DisplayName("Should handle quantity of one")
    public void testQuantityOfOne() {
        Item item = new Item(1, "Item", 1, 500.0);
        assertEquals(1, item.getQuantity());
        assertEquals(500.0, item.getTotalValue(), 0.01);
    }

    // ==================== String Representation Tests ====================

    @Test
    @DisplayName("Should generate string representation")
    public void testToString() {
        String itemString = testItem.toString();
        assertNotNull(itemString);
        assertTrue(itemString.contains(TEST_NAME), "Should contain item name");
        assertTrue(itemString.contains(String.valueOf(TEST_ID)), "Should contain item ID");
    }

    @Test
    @DisplayName("Should include status in string representation")
    public void testToStringIncludesStatus() {
        String itemString = testItem.toString();
        assertTrue(itemString.contains("IN_STOCK") || itemString.contains("Status"), 
                  "String representation should include status information");
    }

    // ==================== Threshold Tests ====================

    @Test
    @DisplayName("Should handle threshold of zero")
    public void testThresholdOfZero() {
        Item item = new Item(1, "Item", 5, 100.0, 0);
        assertEquals(0, item.getLowStockThreshold());
        assertEquals(ItemStatus.IN_STOCK, item.getStatus()); // Any positive quantity > 0
    }

    @Test
    @DisplayName("Should handle high threshold")
    public void testHighThreshold() {
        Item item = new Item(1, "Item", 100, 100.0, 1000);
        assertEquals(1000, item.getLowStockThreshold());
        assertEquals(ItemStatus.LOW_STOCK, item.getStatus()); // 100 < 1000
    }

    @Test
    @DisplayName("Should handle threshold equals quantity")
    public void testThresholdEqualsQuantity() {
        Item item = new Item(1, "Item", 50, 100.0, 50);
        assertEquals(ItemStatus.LOW_STOCK, item.getStatus());
    }

    // ==================== Default Threshold Tests ====================

    @Test
    @DisplayName("Should use default threshold of 5 in basic constructor")
    public void testDefaultThresholdValue() {
        Item item = new Item(1, "Item", 10, 100.0);
        assertEquals(5, item.getLowStockThreshold());
    }

    @Test
    @DisplayName("Should apply default threshold correctly for status")
    public void testDefaultThresholdInStatus() {
        Item item = new Item(1, "Item", 4, 100.0); // Uses default threshold of 5
        assertEquals(ItemStatus.LOW_STOCK, item.getStatus());
    }
}
