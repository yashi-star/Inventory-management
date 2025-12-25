package com.inventory.manager;

import java.util.ArrayList;
import java.util.List;

import com.inventory.exception.InvalidInventoryOperationException;
import com.inventory.exception.InvalidItemException;
import com.inventory.exception.ItemNotFoundException;
import com.inventory.model.Item;

/**
 * Inventory Manager class for managing inventory operations
 */
public class InventoryManager {
    private List<Item> items;

    /**
     * Constructor initializing the inventory
     */
    public InventoryManager() {
        this.items = new ArrayList<>();
    }

    /**
     * Add an item to the inventory
     * @param item The item to add
     * @throws InvalidItemException if item is null or item ID already exists
     * @throws InvalidInventoryOperationException if item data is invalid
     */
    public void addItem(Item item) throws InvalidItemException, InvalidInventoryOperationException {
        if (item == null) {
            throw new InvalidItemException("Item cannot be null");
        }

        if (item.getItemId() <= 0) {
            throw new InvalidItemException("Item ID must be greater than 0");
        }

        if (item.getItemName() == null || item.getItemName().trim().isEmpty()) {
            throw new InvalidItemException("Item name cannot be empty");
        }

        if (item.getQuantity() < 0) {
            throw new InvalidInventoryOperationException("Quantity cannot be negative");
        }

        if (item.getPrice() < 0) {
            throw new InvalidInventoryOperationException("Price cannot be negative");
        }

        // Check if item with same ID already exists
        for (Item existingItem : items) {
            if (existingItem.getItemId() == item.getItemId()) {
                throw new InvalidItemException("Item with ID " + item.getItemId() + " already exists in inventory");
            }
        }

        items.add(new Item(item));
    }

    /**
     * Display all items in the inventory
     * @throws InvalidInventoryOperationException if inventory is empty
     */
    public void displayAllItems() throws InvalidInventoryOperationException {
        if (items.isEmpty()) {
            throw new InvalidInventoryOperationException("Inventory is empty. No items to display.");
        }

        System.out.println("\n" + "=".repeat(80));
        System.out.println("INVENTORY ITEMS");
        System.out.println("=".repeat(80));
        System.out.printf("%-4s | %-20s | %10s | %10s%n", "ID", "Name", "Quantity", "Price");
        System.out.println("-".repeat(80));

        for (Item item : items) {
            System.out.println(item);
        }

        System.out.println("=".repeat(80));
        System.out.printf("Total Items in Inventory: %d%n", items.size());
        System.out.println("=".repeat(80) + "\n");
    }

    /**
     * Update an item in the inventory
     * @param itemId The ID of the item to update
     * @param itemName The new name (pass null to keep existing)
     * @param quantity The new quantity (pass -1 to keep existing)
     * @param price The new price (pass -1 to keep existing)
     * @throws ItemNotFoundException if item with given ID is not found
     * @throws InvalidInventoryOperationException if new values are invalid
     */
    public void updateItem(int itemId, String itemName, int quantity, double price) 
            throws ItemNotFoundException, InvalidInventoryOperationException {
        
        Item itemToUpdate = findItemById(itemId);

        if (itemToUpdate == null) {
            throw new ItemNotFoundException("Item with ID " + itemId + " not found in inventory");
        }

        // Validate new values if provided
        if (itemName != null && !itemName.trim().isEmpty()) {
            itemToUpdate.setItemName(itemName.trim());
        }

        if (quantity >= 0) {
            itemToUpdate.setQuantity(quantity);
        } else if (quantity < -1) {
            throw new InvalidInventoryOperationException("Invalid quantity value");
        }

        if (price >= 0) {
            itemToUpdate.setPrice(price);
        } else if (price < -1) {
            throw new InvalidInventoryOperationException("Invalid price value");
        }
    }

    /**
     * Find an item by ID
     * @param itemId The ID to search for
     * @return The item if found, null otherwise
     */
    private Item findItemById(int itemId) {
        for (Item item : items) {
            if (item.getItemId() == itemId) {
                return item;
            }
        }
        return null;
    }

    /**
     * Get the total number of items in inventory
     * @return Number of items
     */
    public int getItemCount() {
        return items.size();
    }

    /**
     * Check if inventory is empty
     * @return true if empty, false otherwise
     */
    public boolean isEmpty() {
        return items.isEmpty();
    }

    /**
     * Get an item by ID
     * @param itemId The ID to search for
     * @return A copy of the item if found
     * @throws ItemNotFoundException if item is not found
     */
    public Item getItem(int itemId) throws ItemNotFoundException {
        Item item = findItemById(itemId);
        if (item == null) {
            throw new ItemNotFoundException("Item with ID " + itemId + " not found");
        }
        return new Item(item);
    }

    /**
     * Search items by name (case-insensitive)
     * @param itemName The name to search for
     * @return List of matching items
     * @throws InvalidInventoryOperationException if no items found
     */
    public List<Item> searchByName(String itemName) throws InvalidInventoryOperationException {
        if (itemName == null || itemName.trim().isEmpty()) {
            throw new InvalidInventoryOperationException("Search term cannot be empty");
        }

        List<Item> searchResults = new ArrayList<>();
        String searchTerm = itemName.toLowerCase().trim();

        for (Item item : items) {
            if (item.getItemName().toLowerCase().contains(searchTerm)) {
                searchResults.add(new Item(item));
            }
        }

        if (searchResults.isEmpty()) {
            throw new InvalidInventoryOperationException("No items found matching: " + itemName);
        }

        return searchResults;
    }

    /**
     * Delete an item from inventory by ID
     * @param itemId The ID of the item to delete
     * @throws ItemNotFoundException if item is not found
     */
    public void deleteItem(int itemId) throws ItemNotFoundException {
        Item itemToDelete = findItemById(itemId);
        if (itemToDelete == null) {
            throw new ItemNotFoundException("Item with ID " + itemId + " not found in inventory");
        }
        items.remove(itemToDelete);
    }

    /**
     * Display items by status
     * @param status The status to filter by
     * @throws InvalidInventoryOperationException if no items with that status
     */
    public void displayItemsByStatus(com.inventory.model.ItemStatus status) throws InvalidInventoryOperationException {
        List<Item> filteredItems = new ArrayList<>();
        for (Item item : items) {
            if (item.getStatus() == status) {
                filteredItems.add(item);
            }
        }

        if (filteredItems.isEmpty()) {
            throw new InvalidInventoryOperationException("No items found with status: " + status.getDisplayName());
        }

        System.out.println("\n" + "=".repeat(90));
        System.out.println("ITEMS WITH STATUS: " + status.getDisplayName() + " " + status.getSymbol());
        System.out.println("=".repeat(90));
        System.out.printf("%-4s | %-20s | %10s | %10s | %15s%n", "ID", "Name", "Quantity", "Price", "Status");
        System.out.println("-".repeat(90));

        for (Item item : filteredItems) {
            System.out.printf("%-4d | %-20s | %10d | %10.2f | %s%n",
                item.getItemId(), item.getItemName(), item.getQuantity(), 
                item.getPrice(), item.getStatus().getSymbol());
        }

        System.out.println("=".repeat(90));
        System.out.printf("Total Items with %s status: %d%n", status.getDisplayName(), filteredItems.size());
        System.out.println("=".repeat(90) + "\n");
    }

    /**
     * Display inventory statistics and analytics
     */
    public void displayInventoryStatistics() throws InvalidInventoryOperationException {
        if (items.isEmpty()) {
            throw new InvalidInventoryOperationException("Inventory is empty. No statistics to display.");
        }

        int totalItems = items.size();
        int totalQuantity = 0;
        double totalValue = 0;
        double avgPrice = 0;
        int inStockCount = 0;
        int lowStockCount = 0;
        int outOfStockCount = 0;
        double highestPrice = 0;
        double lowestPrice = Double.MAX_VALUE;

        for (Item item : items) {
            totalQuantity += item.getQuantity();
            totalValue += item.getTotalValue();
            if (item.getPrice() > highestPrice) {
                highestPrice = item.getPrice();
            }
            if (item.getPrice() < lowestPrice) {
                lowestPrice = item.getPrice();
            }

            com.inventory.model.ItemStatus status = item.getStatus();
            if (status == com.inventory.model.ItemStatus.IN_STOCK) {
                inStockCount++;
            } else if (status == com.inventory.model.ItemStatus.LOW_STOCK) {
                lowStockCount++;
            } else {
                outOfStockCount++;
            }
        }

        avgPrice = totalItems > 0 ? totalValue / totalQuantity : 0;

        System.out.println("\n" + "=".repeat(80));
        System.out.println("INVENTORY STATISTICS & ANALYTICS");
        System.out.println("=".repeat(80));
        System.out.printf("Total Unique Items:          %d%n", totalItems);
        System.out.printf("Total Quantity in Stock:     %d units%n", totalQuantity);
        System.out.printf("Total Inventory Value:       $%.2f%n", totalValue);
        System.out.printf("Average Price per Unit:      $%.2f%n", avgPrice);
        System.out.printf("Highest Priced Item:         $%.2f%n", highestPrice);
        System.out.printf("Lowest Priced Item:          $%.2f%n", lowestPrice);
        System.out.println("-".repeat(80));
        System.out.printf("Items In Stock:              %d%n", inStockCount);
        System.out.printf("Items Low Stock:             %d%n", lowStockCount);
        System.out.printf("Items Out of Stock:          %d%n", outOfStockCount);
        System.out.println("=".repeat(80) + "\n");
    }

    /**
     * Display search results in formatted table
     * @param searchResults The list of search results
     */
    public void displaySearchResults(List<Item> searchResults) {
        System.out.println("\n" + "=".repeat(90));
        System.out.println("SEARCH RESULTS");
        System.out.println("=".repeat(90));
        System.out.printf("%-4s | %-20s | %10s | %10s | %15s%n", "ID", "Name", "Quantity", "Price", "Status");
        System.out.println("-".repeat(90));

        for (Item item : searchResults) {
            System.out.printf("%-4d | %-20s | %10d | %10.2f | %s%n",
                item.getItemId(), item.getItemName(), item.getQuantity(), 
                item.getPrice(), item.getStatus().getSymbol());
        }

        System.out.println("=".repeat(90));
        System.out.printf("Found %d item(s)%n", searchResults.size());
        System.out.println("=".repeat(90) + "\n");
    }
}

