package com.inventory;

import com.inventory.exception.InvalidInventoryOperationException;
import com.inventory.exception.InvalidItemException;
import com.inventory.exception.ItemNotFoundException;
import com.inventory.manager.InventoryManager;
import com.inventory.model.Item;
import com.inventory.model.ItemStatus;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Integration tests for complete workflows.
 * Tests interactions between multiple components.
 */
@DisplayName("Integration Tests")
public class InventoryIntegrationTest {

    private InventoryManager manager;

    @BeforeEach
    public void setUp() {
        manager = new InventoryManager();
    }

    // ==================== Complete Workflow Tests ====================

    @Test
    @DisplayName("Should complete full item lifecycle: add, update, search, delete")
    public void testCompleteItemLifecycle() throws Exception {
        // Add
        Item laptop = new Item(1, "Laptop", 5, 899.99, 3);
        manager.addItem(laptop);
        
        // Verify add
        List<Item> searchResults = manager.searchByName("Laptop");
        assertEquals(1, searchResults.size());
        assertEquals(5, searchResults.get(0).getQuantity());
        
        // Update
        manager.updateItem(1, "Gaming Laptop", 10, 999.99);
        searchResults = manager.searchByName("Gaming");
        assertEquals(1, searchResults.size());
        assertEquals(10, searchResults.get(0).getQuantity());
        
        // Delete
        manager.deleteItem(1);
        assertThrows(InvalidInventoryOperationException.class, 
                    () -> manager.searchByName("Gaming"));
    }

    @Test
    @DisplayName("Should handle inventory with items at different status levels")
    public void testMultipleStatusLevels() throws Exception {
        // Add items at different quantity levels
        manager.addItem(new Item(1, "In Stock", 10, 100.0, 5));      // IN_STOCK
        manager.addItem(new Item(2, "Low Stock", 3, 100.0, 5));      // LOW_STOCK
        manager.addItem(new Item(3, "Out of Stock", 0, 100.0, 5));   // OUT_OF_STOCK
        
        // Verify statuses
        List<Item> inStock = manager.searchByName("In Stock");
        assertEquals(ItemStatus.IN_STOCK, inStock.get(0).getStatus());
        
        List<Item> lowStock = manager.searchByName("Low Stock");
        assertEquals(ItemStatus.LOW_STOCK, lowStock.get(0).getStatus());
        
        List<Item> outOfStock = manager.searchByName("Out of Stock");
        assertEquals(ItemStatus.OUT_OF_STOCK, outOfStock.get(0).getStatus());
    }

    @Test
    @DisplayName("Should handle status transition on quantity update")
    public void testStatusTransitionOnUpdate() throws Exception {
        Item item = new Item(1, "Item", 10, 100.0, 5);
        manager.addItem(item);
        
        // Verify initial status
        assertEquals(ItemStatus.IN_STOCK, manager.searchByName("Item").get(0).getStatus());
        
        // Update to LOW_STOCK
        manager.updateItem(1, null, 3, -1.0);
        assertEquals(ItemStatus.LOW_STOCK, manager.searchByName("Item").get(0).getStatus());
        
        // Update to OUT_OF_STOCK
        manager.updateItem(1, null, 0, -1.0);
        assertEquals(ItemStatus.OUT_OF_STOCK, manager.searchByName("Item").get(0).getStatus());
        
        // Update back to IN_STOCK
        manager.updateItem(1, null, 10, -1.0);
        assertEquals(ItemStatus.IN_STOCK, manager.searchByName("Item").get(0).getStatus());
    }

    // ==================== Error Scenario Tests ====================

    @Test
    @DisplayName("Should handle duplicate ID prevention workflow")
    public void testDuplicateIDPrevention() throws Exception {
        Item item1 = new Item(1, "Item1", 10, 100.0);
        manager.addItem(item1);
        
        Item item2 = new Item(1, "Item2", 20, 200.0); // Same ID
        
        InvalidItemException exception = assertThrows(InvalidItemException.class,
                                                     () -> manager.addItem(item2));
        assertTrue(exception.getMessage().toLowerCase().contains("duplicate") ||
                  exception.getMessage().toLowerCase().contains("id"));
    }

    @Test
    @DisplayName("Should handle not found on update")
    public void testUpdateNonExistentItemWorkflow() {
        ItemNotFoundException exception = assertThrows(ItemNotFoundException.class,
                                                      () -> manager.updateItem(999, "Name", 10, 100.0));
        assertTrue(exception.getMessage().toLowerCase().contains("not found"));
    }

    @Test
    @DisplayName("Should handle not found on delete")
    public void testDeleteNonExistentItemWorkflow() {
        ItemNotFoundException exception = assertThrows(ItemNotFoundException.class,
                                                      () -> manager.deleteItem(999));
        assertTrue(exception.getMessage().toLowerCase().contains("not found"));
    }

    // ==================== Search Functionality Tests ====================

    @Test
    @DisplayName("Should support complex search scenarios")
    public void testComplexSearchScenarios() throws Exception {
        // Add variety of items
        manager.addItem(new Item(1, "Laptop Computer", 5, 899.99));
        manager.addItem(new Item(2, "Laptop Bag", 20, 49.99));
        manager.addItem(new Item(3, "Laptop Stand", 15, 79.99));
        manager.addItem(new Item(4, "Desktop Computer", 3, 799.99));
        manager.addItem(new Item(5, "Mouse", 50, 29.99));
        
        // Search for "Laptop"
        List<Item> laptopResults = manager.searchByName("Laptop");
        assertEquals(3, laptopResults.size());
        
        // Search for "Computer"
        List<Item> computerResults = manager.searchByName("Computer");
        assertEquals(2, computerResults.size());
        
        // Case insensitive search
        List<Item> lowerResults = manager.searchByName("laptop");
        assertEquals(3, lowerResults.size());
    }

    @Test
    @DisplayName("Should handle partial name matching")
    public void testPartialNameMatching() throws Exception {
        manager.addItem(new Item(1, "Apple iPhone 15", 8, 999.99));
        manager.addItem(new Item(2, "Samsung Galaxy S24", 12, 899.99));
        manager.addItem(new Item(3, "Google Pixel 8", 5, 799.99));
        
        List<Item> appleResults = manager.searchByName("Apple");
        assertEquals(1, appleResults.size());
        
        List<Item> phoneResults = manager.searchByName("iPhone");
        assertEquals(1, phoneResults.size());
    }

    // ==================== Inventory Statistics Tests ====================

    @Test
    @DisplayName("Should calculate statistics correctly")
    public void testStatisticsCalculation() throws Exception {
        manager.addItem(new Item(1, "Item1", 10, 100.0));
        manager.addItem(new Item(2, "Item2", 20, 200.0));
        manager.addItem(new Item(3, "Item3", 30, 300.0));
        
        // Should complete without errors (display methods don't return values)
        assertDoesNotThrow(() -> manager.displayInventoryStatistics());
        assertDoesNotThrow(() -> manager.displayAllItems());
    }

    // ==================== Quantity & Price Management Tests ====================

    @Test
    @DisplayName("Should handle price updates correctly")
    public void testPriceUpdateWorkflow() throws Exception {
        Item item = new Item(1, "Item", 10, 100.0);
        manager.addItem(item);
        
        // Get initial value
        double initialValue = manager.searchByName("Item").get(0).getTotalValue();
        assertEquals(1000.0, initialValue, 0.01);
        
        // Update price
        manager.updateItem(1, null, -1, 150.0);
        double newValue = manager.searchByName("Item").get(0).getTotalValue();
        assertEquals(1500.0, newValue, 0.01);
    }

    @Test
    @DisplayName("Should handle quantity updates correctly")
    public void testQuantityUpdateWorkflow() throws Exception {
        Item item = new Item(1, "Item", 10, 100.0);
        manager.addItem(item);
        
        // Get initial value
        double initialValue = manager.searchByName("Item").get(0).getTotalValue();
        assertEquals(1000.0, initialValue, 0.01);
        
        // Update quantity
        manager.updateItem(1, null, 20, -1.0);
        double newValue = manager.searchByName("Item").get(0).getTotalValue();
        assertEquals(2000.0, newValue, 0.01);
    }

    // ==================== Large Inventory Tests ====================

    @Test
    @DisplayName("Should handle large number of items")
    public void testLargeInventory() throws Exception {
        // Add 100 items
        for (int i = 1; i <= 100; i++) {
            manager.addItem(new Item(i, "Item" + i, i * 10, i * 50.0));
        }
        
        // Search should still work
        List<Item> results = manager.searchByName("Item50");
        assertEquals(1, results.size());
        
        // Delete should work
        manager.deleteItem(50);
        assertThrows(InvalidInventoryOperationException.class,
                    () -> manager.searchByName("Item50"));
    }

    // ==================== Validation & Error Handling Tests ====================

    @Test
    @DisplayName("Should enforce all validation rules")
    public void testComprehensiveValidation() throws Exception {
        // Valid item should work
        manager.addItem(new Item(1, "Valid", 10, 100.0));
        
        // Null item
        assertThrows(InvalidItemException.class, () -> manager.addItem(null));
        
        // Duplicate ID
        assertThrows(InvalidItemException.class, 
                    () -> manager.addItem(new Item(1, "Dup", 10, 100.0)));
        
        // Empty name
        assertThrows(InvalidItemException.class,
                    () -> manager.addItem(new Item(2, "", 10, 100.0)));
        
        // Negative quantity
        assertThrows(InvalidInventoryOperationException.class,
                    () -> manager.addItem(new Item(2, "Item", -5, 100.0)));
        
        // Negative price (zero price is allowed)
        assertThrows(InvalidInventoryOperationException.class,
                    () -> manager.addItem(new Item(2, "Item", 10, -1.0)));
    }

    // ==================== State Consistency Tests ====================

    @Test
    @DisplayName("Should maintain consistent state across operations")
    public void testStateConsistency() throws Exception {
        // Add items
        for (int i = 1; i <= 5; i++) {
            manager.addItem(new Item(i, "Item" + i, i * 10, i * 100.0));
        }
        
        // Perform various operations
        manager.updateItem(1, "Updated1", 50, 500.0);
        manager.updateItem(2, null, 5, -1.0);
        manager.deleteItem(3);
        
        // Verify final state
        List<Item> updated = manager.searchByName("Updated1");
        assertEquals(1, updated.size());
        assertEquals(50, updated.get(0).getQuantity());
        
        List<Item> item2 = manager.searchByName("Item2");
        assertEquals(1, item2.size());
        assertEquals(5, item2.get(0).getQuantity());
        
        assertThrows(InvalidInventoryOperationException.class,
                    () -> manager.searchByName("Item3"));
    }

    // ==================== Edge Case Workflows ====================

    @Test
    @DisplayName("Should handle zero quantity transitions")
    public void testZeroQuantityWorkflow() throws Exception {
        Item item = new Item(1, "Item", 10, 100.0, 3);
        manager.addItem(item);
        
        assertEquals(ItemStatus.IN_STOCK, manager.searchByName("Item").get(0).getStatus());
        
        manager.updateItem(1, null, 0, -1.0);
        assertEquals(ItemStatus.OUT_OF_STOCK, manager.searchByName("Item").get(0).getStatus());
    }

    @Test
    @DisplayName("Should handle threshold boundary conditions")
    public void testThresholdBoundaryWorkflow() throws Exception {
        Item item = new Item(1, "Item", 10, 100.0, 5);
        manager.addItem(item);
        
        // Just above threshold
        manager.updateItem(1, null, 6, -1.0);
        assertEquals(ItemStatus.IN_STOCK, manager.searchByName("Item").get(0).getStatus());
        
        // Exactly at threshold
        manager.updateItem(1, null, 5, -1.0);
        assertEquals(ItemStatus.LOW_STOCK, manager.searchByName("Item").get(0).getStatus());
        
        // Just below threshold
        manager.updateItem(1, null, 4, -1.0);
        assertEquals(ItemStatus.LOW_STOCK, manager.searchByName("Item").get(0).getStatus());
    }

    // ==================== Display Methods Tests ====================

    @Test
    @DisplayName("Display methods should not throw exceptions")
    public void testDisplayMethodsDoNotThrow() throws Exception {
        manager.addItem(new Item(1, "Item1", 10, 100.0, 5));
        manager.addItem(new Item(2, "Item2", 3, 200.0, 5));
        manager.addItem(new Item(3, "Item3", 0, 300.0, 5));
        
        assertDoesNotThrow(() -> manager.displayAllItems());
        assertDoesNotThrow(() -> manager.displayInventoryStatistics());
        assertDoesNotThrow(() -> manager.displayItemsByStatus(ItemStatus.IN_STOCK));
        assertDoesNotThrow(() -> manager.displayItemsByStatus(ItemStatus.LOW_STOCK));
        assertDoesNotThrow(() -> manager.displayItemsByStatus(ItemStatus.OUT_OF_STOCK));
    }
}
