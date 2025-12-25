package com.inventory.app;

import java.util.List;
import java.util.Scanner;

import com.inventory.exception.InvalidInventoryOperationException;
import com.inventory.exception.InvalidItemException;
import com.inventory.exception.ItemNotFoundException;
import com.inventory.manager.InventoryManager;
import com.inventory.model.Item;
import com.inventory.model.ItemStatus;

/**
 * Main application class for Inventory Management System
 * Console-based user interface with enhanced features
 */
public class InventoryApp {
    private static final InventoryManager inventoryManager = new InventoryManager();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        displayWelcome();
        boolean running = true;

        while (running) {
            try {
                displayMenu();
                int choice = getUserChoice();

                switch (choice) {
                    case 1 -> addNewItem();
                    case 2 -> showAllItems();
                    case 3 -> updateExistingItem();
                    case 4 -> searchItem();
                    case 5 -> deleteItem();
                    case 6 -> viewItemStatus();
                    case 7 -> viewInventoryStatistics();
                    case 8 -> {
                        displayExit();
                        running = false;
                    }
                    default -> System.out.println("\n❌ Invalid choice! Please enter a number between 1 and 8.\n");
                }
            } catch (NumberFormatException e) {
                System.out.println("\n❌ Error: Please enter a valid number.\n");
            } catch (Exception e) {
                System.out.println("\n❌ Unexpected error: " + e.getMessage() + "\n");
            }
        }

        scanner.close();
    }

    /**
     * Display welcome message
     */
    private static void displayWelcome() {
        System.out.println("\n" + "=".repeat(80));
        System.out.println("     WELCOME TO ADVANCED INVENTORY MANAGEMENT SYSTEM");
        System.out.println("=".repeat(80) + "\n");
    }

    /**
     * Display main menu options
     */
    private static void displayMenu() {
        System.out.println("\n" + "-".repeat(80));
        System.out.println("MAIN MENU");
        System.out.println("-".repeat(80));
        System.out.println("1. Add New Item to Inventory");
        System.out.println("2. Show All Items in Inventory");
        System.out.println("3. Update Existing Item");
        System.out.println("4. Search Item (by Name or ID)");
        System.out.println("5. Delete Item from Inventory");
        System.out.println("6. View Items by Status");
        System.out.println("7. View Inventory Statistics");
        System.out.println("8. Exit Application");
        System.out.println("-".repeat(80));
        System.out.print("Enter your choice (1-8): ");
    }

    /**
     * Get user choice from console
     */
    private static int getUserChoice() {
        String input = scanner.nextLine().trim();
        return Integer.parseInt(input);
    }

    /**
     * Add a new item to inventory
     */
    private static void addNewItem() {
        System.out.println("\n" + "=".repeat(80));
        System.out.println("ADD NEW ITEM TO INVENTORY");
        System.out.println("=".repeat(80));

        try {
            System.out.print("Enter Item ID: ");
            int itemId = Integer.parseInt(scanner.nextLine().trim());

            System.out.print("Enter Item Name: ");
            String itemName = scanner.nextLine().trim();

            System.out.print("Enter Quantity: ");
            int quantity = Integer.parseInt(scanner.nextLine().trim());

            System.out.print("Enter Price: $");
            double price = Double.parseDouble(scanner.nextLine().trim());

            System.out.print("Enter Low Stock Threshold (default 5): ");
            String thresholdInput = scanner.nextLine().trim();
            int threshold = thresholdInput.isEmpty() ? 5 : Integer.parseInt(thresholdInput);

            Item newItem = new Item(itemId, itemName, quantity, price, threshold);
            inventoryManager.addItem(newItem);

            System.out.println("\n✅ Item added successfully!");
            System.out.println("   " + newItem);

        } catch (NumberFormatException e) {
            System.out.println("\n❌ Error: Invalid input format. ID and Quantity must be integers, Price must be a number.");
            System.out.println("   Details: " + e.getMessage());
        } catch (InvalidItemException e) {
            System.out.println("\n❌ Error: Item could not be added - " + e.getMessage());
        } catch (InvalidInventoryOperationException e) {
            System.out.println("\n❌ Error: Operation failed - " + e.getMessage());
        } catch (Exception e) {
            System.out.println("\n❌ Unexpected error occurred: " + e.getMessage());
        }
    }

    /**
     * Show all items in inventory
     */
    private static void showAllItems() {
        try {
            inventoryManager.displayAllItems();
        } catch (InvalidInventoryOperationException e) {
            System.out.println("\n⚠️  " + e.getMessage());
        } catch (Exception e) {
            System.out.println("\n❌ Unexpected error occurred while displaying items: " + e.getMessage());
        }
    }

    /**
     * Update an existing item in inventory
     */
    private static void updateExistingItem() {
        System.out.println("\n" + "=".repeat(80));
        System.out.println("UPDATE ITEM IN INVENTORY");
        System.out.println("=".repeat(80));

        try {
            System.out.print("Enter Item ID to update: ");
            int itemId = Integer.parseInt(scanner.nextLine().trim());

            // First check if item exists
            Item existingItem = inventoryManager.getItem(itemId);
            System.out.println("\nCurrent Item Details: " + existingItem);

            System.out.println("\n--- Leave field empty to keep current value ---");

            System.out.print("Enter new Item Name (or press Enter to skip): ");
            String newName = scanner.nextLine().trim();
            newName = newName.isEmpty() ? null : newName;

            System.out.print("Enter new Quantity (or press Enter to skip): ");
            String quantityInput = scanner.nextLine().trim();
            int newQuantity = quantityInput.isEmpty() ? -1 : Integer.parseInt(quantityInput);

            System.out.print("Enter new Price (or press Enter to skip): $");
            String priceInput = scanner.nextLine().trim();
            double newPrice = priceInput.isEmpty() ? -1 : Double.parseDouble(priceInput);

            inventoryManager.updateItem(itemId, newName, newQuantity, newPrice);

            Item updatedItem = inventoryManager.getItem(itemId);
            System.out.println("\n✅ Item updated successfully!");
            System.out.println("   " + updatedItem);

        } catch (NumberFormatException e) {
            System.out.println("\n❌ Error: Invalid input format. Quantity must be an integer, Price must be a number.");
            System.out.println("   Details: " + e.getMessage());
        } catch (ItemNotFoundException e) {
            System.out.println("\n❌ Error: " + e.getMessage());
        } catch (InvalidInventoryOperationException e) {
            System.out.println("\n❌ Error: Operation failed - " + e.getMessage());
        } catch (Exception e) {
            System.out.println("\n❌ Unexpected error occurred: " + e.getMessage());
        }
    }

    /**
     * Display exit message
     */
    private static void displayExit() {
        System.out.println("\n" + "=".repeat(80));
        System.out.println("Thank you for using Inventory Management System!");
        System.out.println("Exiting application...");
        System.out.println("=".repeat(80) + "\n");
    }

    /**
     * Search for items by name
     */
    private static void searchItem() {
        System.out.println("\n" + "=".repeat(80));
        System.out.println("SEARCH ITEM IN INVENTORY");
        System.out.println("=".repeat(80));

        try {
            System.out.print("Enter Item Name (or partial name) to search: ");
            String searchTerm = scanner.nextLine().trim();

            List<Item> searchResults = inventoryManager.searchByName(searchTerm);
            inventoryManager.displaySearchResults(searchResults);

        } catch (InvalidInventoryOperationException e) {
            System.out.println("\n⚠️  " + e.getMessage());
        } catch (Exception e) {
            System.out.println("\n❌ Unexpected error occurred during search: " + e.getMessage());
        }
    }

    /**
     * Delete an item from inventory
     */
    private static void deleteItem() {
        System.out.println("\n" + "=".repeat(80));
        System.out.println("DELETE ITEM FROM INVENTORY");
        System.out.println("=".repeat(80));

        try {
            System.out.print("Enter Item ID to delete: ");
            int itemId = Integer.parseInt(scanner.nextLine().trim());

            // Show item before deletion
            Item itemToDelete = inventoryManager.getItem(itemId);
            System.out.println("\nItem to be deleted: " + itemToDelete);

            System.out.print("\n⚠️  Are you sure you want to delete this item? (yes/no): ");
            String confirmation = scanner.nextLine().trim().toLowerCase();

            if (confirmation.equals("yes") || confirmation.equals("y")) {
                inventoryManager.deleteItem(itemId);
                System.out.println("\n✅ Item deleted successfully!");
            } else {
                System.out.println("\n⚠️  Deletion cancelled.");
            }

        } catch (NumberFormatException e) {
            System.out.println("\n❌ Error: Item ID must be a number.");
        } catch (ItemNotFoundException e) {
            System.out.println("\n❌ Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("\n❌ Unexpected error occurred: " + e.getMessage());
        }
    }

    /**
     * View items by status
     */
    private static void viewItemStatus() {
        System.out.println("\n" + "=".repeat(80));
        System.out.println("VIEW ITEMS BY STATUS");
        System.out.println("=".repeat(80));

        try {
            System.out.println("\nSelect Status:");
            System.out.println("1. In Stock (" + ItemStatus.IN_STOCK.getSymbol() + ")");
            System.out.println("2. Low Stock (" + ItemStatus.LOW_STOCK.getSymbol() + ")");
            System.out.println("3. Out of Stock (" + ItemStatus.OUT_OF_STOCK.getSymbol() + ")");
            System.out.print("Enter your choice (1-3): ");

            int statusChoice = getUserChoice();
            ItemStatus selectedStatus = null;

            switch (statusChoice) {
                case 1 -> selectedStatus = ItemStatus.IN_STOCK;
                case 2 -> selectedStatus = ItemStatus.LOW_STOCK;
                case 3 -> selectedStatus = ItemStatus.OUT_OF_STOCK;
                default -> {
                    System.out.println("\n❌ Invalid choice!");
                    return;
                }
            }

            inventoryManager.displayItemsByStatus(selectedStatus);

        } catch (NumberFormatException e) {
            System.out.println("\n❌ Error: Please enter a valid number.");
        } catch (InvalidInventoryOperationException e) {
            System.out.println("\n⚠️  " + e.getMessage());
        } catch (Exception e) {
            System.out.println("\n❌ Unexpected error occurred: " + e.getMessage());
        }
    }

    /**
     * View inventory statistics and analytics
     */
    private static void viewInventoryStatistics() {
        try {
            inventoryManager.displayInventoryStatistics();
        } catch (InvalidInventoryOperationException e) {
            System.out.println("\n⚠️  " + e.getMessage());
        } catch (Exception e) {
            System.out.println("\n❌ Unexpected error occurred while displaying statistics: " + e.getMessage());
        }
    }
}
