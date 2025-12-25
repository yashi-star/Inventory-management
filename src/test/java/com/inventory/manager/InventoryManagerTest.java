package com.inventory.manager;

import com.inventory.exception.InvalidInventoryOperationException;
import com.inventory.exception.InvalidItemException;
import com.inventory.exception.ItemNotFoundException;
import com.inventory.model.Item;
import com.inventory.model.ItemStatus;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Comprehensive unit tests for InventoryManager class.
 * Tests CRUD operations, search, filtering, and validation.
 */
@DisplayName("InventoryManager Tests")
public class InventoryManagerTest {

    private InventoryManager manager;

    @BeforeEach
    public void setUp() {
        manager = new InventoryManager();
    }

    // ==================== Add Item Tests ====================

    @Test
    @DisplayName("Should add valid item successfully")
    public void testAddItemSuccess() throws Exception {
        Item item = new Item(1, "Laptop", 10, 899.99);
        
        assertDoesNotThrow(() -> manager.addItem(item));
        assertDoesNotThrow(() -> manager.searchByName("Laptop"));
    }

    @Test
    @DisplayName("Should throw InvalidItemException when adding null item")
    public void testAddNullItem() {
        assertThrows(InvalidItemException.class, () -> manager.addItem(null),
                    "Should throw InvalidItemException for null item");
    }

    @Test
    @DisplayName("Should throw InvalidItemException for duplicate item ID")
    public void testAddDuplicateItemId() throws Exception {
        Item item1 = new Item(1, "Laptop", 10, 899.99);
        Item item2 = new Item(1, "Phone", 5, 499.99);
        
        manager.addItem(item1);
        
        InvalidItemException exception = assertThrows(InvalidItemException.class, 
                                                     () -> manager.addItem(item2));
        assertTrue(exception.getMessage().contains("duplicate") || 
                  exception.getMessage().contains("ID"),
                  "Exception message should mention duplicate ID");
    }

    @Test
    @DisplayName("Should throw InvalidItemException for empty item name")
    public void testAddItemWithEmptyName() {
        Item item = new Item(1, "", 10, 899.99);
        
        assertThrows(InvalidItemException.class, () -> manager.addItem(item),
                    "Should throw InvalidItemException for empty name");
    }

    @Test
    @DisplayName("Should throw InvalidItemException for null item name")
    public void testAddItemWithNullName() {
        assertThrows(InvalidItemException.class, () -> {
            manager.addItem(new Item(1, null, 10, 899.99));
        });
    }

    @Test
    @DisplayName("Should throw InvalidInventoryOperationException for negative quantity")
    public void testAddItemWithNegativeQuantity() {
        Item item = new Item(1, "Laptop", -5, 899.99);
        
        assertThrows(InvalidInventoryOperationException.class, () -> manager.addItem(item),
                    "Should throw exception for negative quantity");
    }

    @Test
    @DisplayName("Should throw InvalidInventoryOperationException for negative price")
    public void testAddItemWithNegativePrice() {
        Item item = new Item(1, "Laptop", 10, -50.0);
        
        assertThrows(InvalidInventoryOperationException.class, () -> manager.addItem(item),
                    "Should throw exception for negative price");
    }

    @Test
    @DisplayName("Should allow zero price (valid price)")
    public void testAddItemWithZeroPrice() throws InvalidItemException, InvalidInventoryOperationException {
        Item item = new Item(1, "Laptop", 10, 0.0);
        
        assertDoesNotThrow(() -> manager.addItem(item),
                    "Should allow zero price");
        assertEquals(1, manager.getItemCount());
    }

    @Test
    @DisplayName("Should add multiple items successfully")
    public void testAddMultipleItems() throws Exception {
        manager.addItem(new Item(1, "Laptop", 10, 899.99));
        manager.addItem(new Item(2, "Mouse", 50, 29.99));
        manager.addItem(new Item(3, "Keyboard", 30, 79.99));
        
        assertTrue(manager.searchByName("Laptop").size() > 0);
        assertTrue(manager.searchByName("Mouse").size() > 0);
        assertTrue(manager.searchByName("Keyboard").size() > 0);
    }

    @Test
    @DisplayName("Should create defensive copy when adding item")
    public void testAddItemDefensiveCopy() throws Exception {
        Item originalItem = new Item(1, "Laptop", 10, 899.99);
        manager.addItem(originalItem);
        
        originalItem.setQuantity(100); // Modify original
        
        List<Item> results = manager.searchByName("Laptop");
        assertEquals(10, results.get(0).getQuantity(), "Manager should have copy with original quantity");
    }

    // ==================== Update Item Tests ====================

    @Test
    @DisplayName("Should update item successfully")
    public void testUpdateItemSuccess() throws Exception {
        manager.addItem(new Item(1, "Laptop", 10, 899.99));
        
        assertDoesNotThrow(() -> manager.updateItem(1, "New Laptop", 15, 999.99));
    }

    @Test
    @DisplayName("Should throw ItemNotFoundException for non-existent item")
    public void testUpdateNonExistentItem() {
        ItemNotFoundException exception = assertThrows(ItemNotFoundException.class,
                                                      () -> manager.updateItem(999, "Name", 10, 100.0));
        assertTrue(exception.getMessage().contains("not found"),
                  "Exception message should indicate item not found");
    }

    @Test
    @DisplayName("Should skip update with null name")
    public void testUpdateItemSkipNameWithNull() throws Exception {
        manager.addItem(new Item(1, "Original", 10, 100.0));
        
        manager.updateItem(1, null, -1, -1.0);
        
        List<Item> results = manager.searchByName("Original");
        assertEquals(1, results.size(), "Name should remain unchanged");
    }

    @Test
    @DisplayName("Should skip update with negative quantity")
    public void testUpdateItemSkipQuantityWithNegative() throws Exception {
        manager.addItem(new Item(1, "Item", 10, 100.0));
        
        manager.updateItem(1, "Item", -1, -1.0); // -1 means skip
        
        List<Item> results = manager.searchByName("Item");
        assertEquals(10, results.get(0).getQuantity(), "Quantity should remain unchanged");
    }

    @Test
    @DisplayName("Should skip empty name update (does not modify name)")
    public void testUpdateItemEmptyName() throws Exception {
        manager.addItem(new Item(1, "Item", 10, 100.0));
        
        // Empty name is skipped, no exception thrown
        assertDoesNotThrow(() -> manager.updateItem(1, "", 15, 100.0));
        
        // Verify name was not updated
        List<Item> results = manager.searchByName("Item");
        assertEquals(1, results.size());
        assertEquals("Item", results.get(0).getItemName());
    }

    @Test
    @DisplayName("Should throw exception for negative quantity in update")
    public void testUpdateItemNegativeQuantity() throws Exception {
        manager.addItem(new Item(1, "Item", 10, 100.0));
        
        assertThrows(InvalidInventoryOperationException.class,
                    () -> manager.updateItem(1, "Item", -5, 100.0));
    }

    @Test
    @DisplayName("Should throw exception for invalid price in update")
    public void testUpdateItemInvalidPrice() throws Exception {
        manager.addItem(new Item(1, "Item", 10, 100.0));
        
        assertThrows(InvalidInventoryOperationException.class,
                    () -> manager.updateItem(1, "Item", 15, -50.0));
    }

    // ==================== Delete Item Tests ====================

    @Test
    @DisplayName("Should delete existing item successfully")
    public void testDeleteItemSuccess() throws Exception {
        manager.addItem(new Item(1, "Item", 10, 100.0));
        
        assertDoesNotThrow(() -> manager.deleteItem(1));
        
        assertThrows(InvalidInventoryOperationException.class,
                    () -> manager.searchByName("Item"));
    }

    @Test
    @DisplayName("Should throw ItemNotFoundException for deleting non-existent item")
    public void testDeleteNonExistentItem() {
        ItemNotFoundException exception = assertThrows(ItemNotFoundException.class,
                                                      () -> manager.deleteItem(999));
        assertTrue(exception.getMessage().contains("not found"));
    }

    @Test
    @DisplayName("Should delete correct item when multiple exist")
    public void testDeleteSpecificItemMultiple() throws Exception {
        manager.addItem(new Item(1, "Item1", 10, 100.0));
        manager.addItem(new Item(2, "Item2", 20, 200.0));
        manager.addItem(new Item(3, "Item3", 30, 300.0));
        
        manager.deleteItem(2);
        
        assertTrue(manager.searchByName("Item1").size() > 0);
        assertThrows(InvalidInventoryOperationException.class, () -> manager.searchByName("Item2"));
        assertTrue(manager.searchByName("Item3").size() > 0);
    }

    // ==================== Search Item Tests ====================

    @Test
    @DisplayName("Should find item by exact name")
    public void testSearchByNameExact() throws Exception {
        manager.addItem(new Item(1, "Laptop", 10, 899.99));
        
        List<Item> results = manager.searchByName("Laptop");
        
        assertEquals(1, results.size());
        assertEquals("Laptop", results.get(0).getItemName());
    }

    @Test
    @DisplayName("Should find item by partial name")
    public void testSearchByNamePartial() throws Exception {
        manager.addItem(new Item(1, "Laptop Computer", 10, 899.99));
        
        List<Item> results = manager.searchByName("Laptop");
        
        assertEquals(1, results.size());
        assertTrue(results.get(0).getItemName().contains("Laptop"));
    }

    @Test
    @DisplayName("Should search case-insensitively")
    public void testSearchByNameCaseInsensitive() throws Exception {
        manager.addItem(new Item(1, "Laptop", 10, 899.99));
        
        List<Item> results1 = manager.searchByName("laptop");
        List<Item> results2 = manager.searchByName("LAPTOP");
        List<Item> results3 = manager.searchByName("LaPtOp");
        
        assertEquals(1, results1.size());
        assertEquals(1, results2.size());
        assertEquals(1, results3.size());
    }

    @Test
    @DisplayName("Should find multiple items matching search term")
    public void testSearchByNameMultipleMatches() throws Exception {
        manager.addItem(new Item(1, "Laptop", 10, 899.99));
        manager.addItem(new Item(2, "Laptop Bag", 5, 49.99));
        manager.addItem(new Item(3, "Laptop Stand", 8, 79.99));
        
        List<Item> results = manager.searchByName("Laptop");
        
        assertEquals(3, results.size());
    }

    @Test
    @DisplayName("Should throw exception when no items found")
    public void testSearchByNameNotFound() throws Exception {
        manager.addItem(new Item(1, "Laptop", 10, 899.99));
        
        assertThrows(InvalidInventoryOperationException.class, () -> manager.searchByName("Phone"));
    }

    @Test
    @DisplayName("Should throw exception for empty search term")
    public void testSearchByNameEmpty() {
        assertThrows(InvalidInventoryOperationException.class, () -> manager.searchByName(""));
    }

    @Test
    @DisplayName("Should throw exception for null search term")
    public void testSearchByNameNull() {
        assertThrows(InvalidInventoryOperationException.class, () -> manager.searchByName(null));
    }

    @Test
    @DisplayName("Search results should be defensive copies")
    public void testSearchResultsDefensiveCopies() throws Exception {
        manager.addItem(new Item(1, "Laptop", 10, 899.99));
        
        List<Item> results = manager.searchByName("Laptop");
        results.get(0).setQuantity(100); // Modify result
        
        List<Item> resultsAgain = manager.searchByName("Laptop");
        assertEquals(10, resultsAgain.get(0).getQuantity(), "Original should be unchanged");
    }

    // ==================== Display by Status Tests ====================

    @Test
    @DisplayName("Should display items by IN_STOCK status")
    public void testDisplayByStatusInStock() throws Exception {
        manager.addItem(new Item(1, "Item1", 10, 100.0, 5)); // IN_STOCK
        manager.addItem(new Item(2, "Item2", 3, 100.0, 5));  // LOW_STOCK
        manager.addItem(new Item(3, "Item3", 0, 100.0, 5));  // OUT_OF_STOCK
        
        assertDoesNotThrow(() -> manager.displayItemsByStatus(ItemStatus.IN_STOCK));
    }

    @Test
    @DisplayName("Should display items by LOW_STOCK status")
    public void testDisplayByStatusLowStock() throws Exception {
        manager.addItem(new Item(1, "Item1", 10, 100.0, 5)); // IN_STOCK
        manager.addItem(new Item(2, "Item2", 3, 100.0, 5));  // LOW_STOCK
        manager.addItem(new Item(3, "Item3", 0, 100.0, 5));  // OUT_OF_STOCK
        
        assertDoesNotThrow(() -> manager.displayItemsByStatus(ItemStatus.LOW_STOCK));
    }

    @Test
    @DisplayName("Should display items by OUT_OF_STOCK status")
    public void testDisplayByStatusOutOfStock() throws Exception {
        manager.addItem(new Item(1, "Item1", 10, 100.0, 5)); // IN_STOCK
        manager.addItem(new Item(2, "Item2", 3, 100.0, 5));  // LOW_STOCK
        manager.addItem(new Item(3, "Item3", 0, 100.0, 5));  // OUT_OF_STOCK
        
        assertDoesNotThrow(() -> manager.displayItemsByStatus(ItemStatus.OUT_OF_STOCK));
    }

    // ==================== Statistics Tests ====================

    @Test
    @DisplayName("Should display statistics without error")
    public void testDisplayStatisticsSuccess() throws Exception {
        manager.addItem(new Item(1, "Laptop", 10, 899.99));
        manager.addItem(new Item(2, "Mouse", 50, 29.99));
        
        assertDoesNotThrow(() -> manager.displayInventoryStatistics());
    }

    @Test
    @DisplayName("Should throw exception when displaying statistics on empty inventory")
    public void testDisplayStatisticsEmpty() {
        assertThrows(InvalidInventoryOperationException.class,
                    () -> manager.displayInventoryStatistics());
    }

    // ==================== Display All Items Tests ====================

    @Test
    @DisplayName("Should display all items without error")
    public void testDisplayAllItemsSuccess() throws Exception {
        manager.addItem(new Item(1, "Laptop", 10, 899.99));
        manager.addItem(new Item(2, "Mouse", 50, 29.99));
        
        assertDoesNotThrow(() -> manager.displayAllItems());
    }

    @Test
    @DisplayName("Should throw exception when displaying items on empty inventory")
    public void testDisplayAllItemsEmpty() {
        assertThrows(InvalidInventoryOperationException.class,
                    () -> manager.displayAllItems());
    }

    // ==================== Edge Cases ====================

    @Test
    @DisplayName("Should handle very large quantity")
    public void testLargeQuantity() throws Exception {
        manager.addItem(new Item(1, "Item", 1000000, 50.0));
        
        List<Item> results = manager.searchByName("Item");
        assertEquals(1000000, results.get(0).getQuantity());
    }

    @Test
    @DisplayName("Should handle very large price")
    public void testLargePrice() throws Exception {
        manager.addItem(new Item(1, "Item", 5, 100000.99));
        
        List<Item> results = manager.searchByName("Item");
        assertEquals(100000.99, results.get(0).getPrice(), 0.01);
    }

    @Test
    @DisplayName("Should handle small decimal prices")
    public void testSmallDecimalPrice() throws Exception {
        manager.addItem(new Item(1, "Item", 100, 0.99));
        
        List<Item> results = manager.searchByName("Item");
        assertEquals(0.99, results.get(0).getPrice(), 0.01);
    }

    @Test
    @DisplayName("Should handle quantity of zero")
    public void testZeroQuantity() throws Exception {
        manager.addItem(new Item(1, "Item", 0, 100.0));
        
        List<Item> results = manager.searchByName("Item");
        assertEquals(0, results.get(0).getQuantity());
    }

    @Test
    @DisplayName("Should handle quantity of one")
    public void testQuantityOne() throws Exception {
        manager.addItem(new Item(1, "Item", 1, 100.0));
        
        List<Item> results = manager.searchByName("Item");
        assertEquals(1, results.get(0).getQuantity());
    }

    // ==================== Special Characters ====================

    @Test
    @DisplayName("Should handle special characters in item name")
    public void testItemNameSpecialCharacters() throws Exception {
        manager.addItem(new Item(1, "Item-Name_2.0", 10, 100.0));
        
        List<Item> results = manager.searchByName("Item-Name");
        assertEquals(1, results.size());
    }

    @Test
    @DisplayName("Should handle spaces in item name")
    public void testItemNameWithSpaces() throws Exception {
        manager.addItem(new Item(1, "Item Name With Spaces", 10, 100.0));
        
        List<Item> results = manager.searchByName("Item Name");
        assertEquals(1, results.size());
    }

    // ==================== Concurrent Operations ====================

    @Test
    @DisplayName("Should handle multiple additions and deletions")
    public void testMultipleOperations() throws Exception {
        manager.addItem(new Item(1, "Item1", 10, 100.0));
        manager.addItem(new Item(2, "Item2", 20, 200.0));
        manager.addItem(new Item(3, "Item3", 30, 300.0));
        
        manager.updateItem(1, "Updated1", 15, 150.0);
        manager.deleteItem(2);
        manager.addItem(new Item(4, "Item4", 40, 400.0));
        
        assertTrue(manager.searchByName("Updated1").size() > 0);
        assertThrows(InvalidInventoryOperationException.class, () -> manager.searchByName("Item2"));
        assertTrue(manager.searchByName("Item4").size() > 0);
    }

    // ==================== State Tests ====================

    @Test
    @DisplayName("Should maintain state across multiple operations")
    public void testStateConsistency() throws Exception {
        manager.addItem(new Item(1, "Item1", 10, 100.0));
        manager.updateItem(1, "Updated", 20, 150.0);
        
        List<Item> results = manager.searchByName("Updated");
        assertEquals(1, results.size());
        assertEquals(20, results.get(0).getQuantity());
        assertEquals(150.0, results.get(0).getPrice(), 0.01);
    }
}
