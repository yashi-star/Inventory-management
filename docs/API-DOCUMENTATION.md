# API Documentation - Inventory Management System

## Table of Contents
1. [Overview](#overview)
2. [Item Class API](#item-class-api)
3. [ItemStatus Enum API](#itemstatus-enum-api)
4. [InventoryManager Class API](#inventorymanager-class-api)
5. [InventoryApp Class API](#inventoryapp-class-api)
6. [Exception Classes API](#exception-classes-api)
7. [Usage Examples](#usage-examples)
8. [Error Handling Guide](#error-handling-guide)

---

## Overview

This document provides complete API reference for all public classes, methods, and interfaces in the Inventory Management System.

### API Conventions
- **Return Values**: Methods return data or void
- **Exceptions**: Methods throw checked exceptions that must be caught
- **Null Safety**: Methods validate null inputs and throw appropriate exceptions
- **Immutability**: Item copies are made to prevent external modification

---

## Item Class API

**Location**: `com.inventory.model.Item`  
**Purpose**: Represents a single inventory item with complete tracking information

### Constructors

#### Constructor 1: Basic Item
```java
public Item(int itemId, String itemName, int quantity, double price)
```
**Purpose**: Create an item with default low stock threshold of 5

**Parameters**:
- `itemId` (int): Unique identifier for the item
- `itemName` (String): Name of the item
- `quantity` (int): Current quantity in stock
- `price` (double): Unit price of the item

**Example**:
```java
Item laptop = new Item(1, "Laptop", 10, 899.99);
```

**Throws**:
- None directly, but validation happens in constructor

---

#### Constructor 2: Item with Custom Threshold
```java
public Item(int itemId, String itemName, int quantity, double price, int lowStockThreshold)
```
**Purpose**: Create an item with custom low stock threshold

**Parameters**:
- `itemId` (int): Unique identifier for the item
- `itemName` (String): Name of the item
- `quantity` (int): Current quantity in stock
- `price` (double): Unit price of the item
- `lowStockThreshold` (int): Quantity level below which item is considered "LOW_STOCK"

**Example**:
```java
Item phone = new Item(2, "iPhone 15", 5, 999.99, 10);  // Alert when < 10
```

---

#### Constructor 3: Copy Constructor
```java
public Item(Item item)
```
**Purpose**: Create a defensive copy of an existing item

**Parameters**:
- `item` (Item): Item to copy

**Example**:
```java
Item itemCopy = new Item(originalItem);  // Independent copy
itemCopy.setQuantity(15);  // Doesn't affect originalItem
```

---

### Methods

#### Get Methods (Accessors)

##### getItemId()
```java
public int getItemId()
```
**Returns**: Item's unique identifier  
**Exception**: None

```java
int id = item.getItemId();
System.out.println("ID: " + id);
```

---

##### getItemName()
```java
public String getItemName()
```
**Returns**: Name of the item  
**Exception**: None

```java
String name = item.getItemName();
```

---

##### getQuantity()
```java
public int getQuantity()
```
**Returns**: Current quantity in stock  
**Exception**: None

```java
int currentStock = item.getQuantity();
```

---

##### getPrice()
```java
public double getPrice()
```
**Returns**: Unit price of the item  
**Exception**: None

```java
double unitPrice = item.getPrice();
```

---

##### getLowStockThreshold()
```java
public int getLowStockThreshold()
```
**Returns**: Threshold below which item is marked as LOW_STOCK  
**Exception**: None

```java
int threshold = item.getLowStockThreshold();
```

---

##### getCreatedDate()
```java
public long getCreatedDate()
```
**Returns**: Creation timestamp (milliseconds since epoch)  
**Exception**: None

```java
long created = item.getCreatedDate();
System.out.println("Created: " + new Date(created));
```

---

##### getLastModifiedDate()
```java
public long getLastModifiedDate()
```
**Returns**: Last modification timestamp  
**Exception**: None

```java
long modified = item.getLastModifiedDate();
```

---

#### Set Methods (Mutators)

##### setQuantity()
```java
public void setQuantity(int quantity)
```
**Purpose**: Update item quantity and record modification time

**Parameters**:
- `quantity` (int): New quantity (must be >= 0)

**Exception**: None (validation in InventoryManager)

```java
item.setQuantity(15);
```

---

##### setPrice()
```java
public void setPrice(double price)
```
**Purpose**: Update item price and record modification time

**Parameters**:
- `price` (double): New price (must be > 0)

**Exception**: None (validation in InventoryManager)

```java
item.setPrice(1199.99);
```

---

##### setLowStockThreshold()
```java
public void setLowStockThreshold(int threshold)
```
**Purpose**: Update low stock threshold

**Parameters**:
- `threshold` (int): New threshold value

**Exception**: None

```java
item.setLowStockThreshold(20);
```

---

#### Business Logic Methods

##### getStatus()
```java
public ItemStatus getStatus()
```
**Purpose**: Determine current status based on quantity vs threshold

**Returns**: `ItemStatus` enum value
- `IN_STOCK` - quantity > threshold
- `LOW_STOCK` - 0 < quantity <= threshold
- `OUT_OF_STOCK` - quantity == 0

**Exception**: None

```java
ItemStatus status = item.getStatus();
if (status == ItemStatus.LOW_STOCK) {
    System.out.println("Reorder needed!");
}
```

---

##### getTotalValue()
```java
public double getTotalValue()
```
**Purpose**: Calculate total inventory value (quantity × price)

**Returns**: Total value as double

**Exception**: None

```java
double inventoryValue = item.getTotalValue();
System.out.println("Value: $" + inventoryValue);
```

---

##### toString()
```java
public String toString()
```
**Purpose**: Get formatted string representation of item

**Returns**: Formatted item details

**Exception**: None

```java
System.out.println(item);
// Output: Item{ID=1, Name='Laptop', Qty=10, Price=$899.99, Status=IN_STOCK, Value=$8999.90}
```

---

## ItemStatus Enum API

**Location**: `com.inventory.model.ItemStatus`  
**Purpose**: Type-safe enumeration of inventory item statuses

### Enum Values

```java
public enum ItemStatus {
    IN_STOCK,       // Sufficient quantity (qty > threshold)
    LOW_STOCK,      // Below threshold but available (0 < qty <= threshold)
    OUT_OF_STOCK    // No items available (qty == 0)
}
```

### Methods

#### getStatus() - Static Factory Method
```java
public static ItemStatus getStatus(int quantity, int threshold)
```
**Purpose**: Determine status based on quantity and threshold values

**Parameters**:
- `quantity` (int): Current quantity
- `threshold` (int): Low stock threshold

**Returns**: Appropriate ItemStatus

**Logic**:
```
if (quantity > threshold) return IN_STOCK
if (quantity > 0) return LOW_STOCK
else return OUT_OF_STOCK
```

**Example**:
```java
ItemStatus s1 = ItemStatus.getStatus(20, 10);  // Returns IN_STOCK
ItemStatus s2 = ItemStatus.getStatus(5, 10);   // Returns LOW_STOCK
ItemStatus s3 = ItemStatus.getStatus(0, 10);   // Returns OUT_OF_STOCK
```

---

#### getDisplayName()
```java
public String getDisplayName()
```
**Returns**: Human-readable status name

**Values**:
- `IN_STOCK` → "In Stock"
- `LOW_STOCK` → "Low Stock"
- `OUT_OF_STOCK` → "Out of Stock"

**Example**:
```java
System.out.println(ItemStatus.IN_STOCK.getDisplayName());  // "In Stock"
```

---

#### getSymbol()
```java
public String getSymbol()
```
**Returns**: Single character symbol for display

**Values**:
- `IN_STOCK` → "✓"
- `LOW_STOCK` → "⚠"
- `OUT_OF_STOCK` → "✗"

**Example**:
```java
System.out.print(ItemStatus.LOW_STOCK.getSymbol());  // ⚠
```

---

## InventoryManager Class API

**Location**: `com.inventory.manager.InventoryManager`  
**Purpose**: Core business logic for inventory operations

### Constructor

```java
public InventoryManager()
```
**Purpose**: Initialize empty inventory

**Example**:
```java
InventoryManager manager = new InventoryManager();
```

---

### Core Operations

#### addItem()
```java
public void addItem(Item item) 
    throws InvalidItemException, InvalidInventoryOperationException
```
**Purpose**: Add new item to inventory with comprehensive validation

**Parameters**:
- `item` (Item): Item object to add

**Validation Checks**:
✓ Item is not null  
✓ Item ID is unique (not already in inventory)  
✓ Item name is not empty  
✓ Quantity >= 0  
✓ Price > 0  

**Exceptions**:
- `InvalidItemException` - Item is null, duplicate ID, or invalid data
- `InvalidInventoryOperationException` - Negative quantity or price

**Example**:
```java
try {
    Item newItem = new Item(10, "Desk", 5, 149.99, 3);
    manager.addItem(newItem);
    System.out.println("Item added successfully");
} catch (InvalidItemException e) {
    System.out.println("Error: " + e.getMessage());
} catch (InvalidInventoryOperationException e) {
    System.out.println("Operation failed: " + e.getMessage());
}
```

---

#### updateItem()
```java
public void updateItem(int itemId, String name, int quantity, double price)
    throws ItemNotFoundException, InvalidInventoryOperationException
```
**Purpose**: Update item details with selective field updates

**Parameters**:
- `itemId` (int): ID of item to update
- `name` (String): New name (null = skip update)
- `quantity` (int): New quantity (-1 = skip update)
- `price` (double): New price (-1.0 = skip update)

**Validation Checks**:
✓ Item with ID exists  
✓ Name is not empty (if provided)  
✓ Quantity >= 0 (if provided)  
✓ Price > 0 (if provided)  

**Exceptions**:
- `ItemNotFoundException` - Item ID not found
- `InvalidInventoryOperationException` - Invalid values

**Example**:
```java
try {
    manager.updateItem(1, "Updated Name", 20, 199.99);
    // Or selectively update:
    manager.updateItem(1, null, 25, -1.0);  // Update only quantity
} catch (ItemNotFoundException e) {
    System.out.println("Item not found: " + e.getMessage());
} catch (InvalidInventoryOperationException e) {
    System.out.println("Invalid operation: " + e.getMessage());
}
```

---

#### deleteItem()
```java
public void deleteItem(int itemId)
    throws ItemNotFoundException
```
**Purpose**: Remove item from inventory

**Parameters**:
- `itemId` (int): ID of item to delete

**Exceptions**:
- `ItemNotFoundException` - Item with ID doesn't exist

**Example**:
```java
try {
    manager.deleteItem(5);
    System.out.println("Item deleted");
} catch (ItemNotFoundException e) {
    System.out.println("Cannot delete: " + e.getMessage());
}
```

---

#### searchByName()
```java
public List<Item> searchByName(String itemName)
    throws InvalidInventoryOperationException
```
**Purpose**: Search for items by partial name match (case-insensitive)

**Parameters**:
- `itemName` (String): Search term (case-insensitive)

**Search Logic**:
- Converts search term to lowercase
- Checks if item name contains search term (case-insensitive)
- Returns copies of matching items

**Returns**: List<Item> containing matching items

**Exceptions**:
- `InvalidInventoryOperationException` - No matches found

**Example**:
```java
try {
    List<Item> results = manager.searchByName("lap");
    // Will find "Laptop", "Laptop Stand", etc.
    for (Item item : results) {
        System.out.println(item.getItemName());
    }
} catch (InvalidInventoryOperationException e) {
    System.out.println("No items found: " + e.getMessage());
}
```

---

#### displayAllItems()
```java
public void displayAllItems()
```
**Purpose**: Display all items in formatted table

**Exceptions**: None

**Output Format**:
```
╔════════════════════════════════════════════════════════╗
║                   INVENTORY LIST                       ║
╚════════════════════════════════════════════════════════╝
ID | Name      | Quantity | Price  | Status    | Value
1  | Laptop    | 10       | 899.99 | IN_STOCK  | 8999.90
2  | Phone     | 5        | 499.99 | LOW_STOCK | 2499.95
```

**Example**:
```java
manager.displayAllItems();
```

---

#### displayItemsByStatus()
```java
public void displayItemsByStatus(ItemStatus status)
```
**Purpose**: Display items filtered by status

**Parameters**:
- `status` (ItemStatus): Status to filter by

**Exceptions**: None

**Example**:
```java
// Show all low stock items
manager.displayItemsByStatus(ItemStatus.LOW_STOCK);
```

---

#### displayInventoryStatistics()
```java
public void displayInventoryStatistics()
```
**Purpose**: Display comprehensive inventory analytics

**Metrics Calculated**:
1. Total items in inventory
2. Total quantity across all items
3. Total inventory value ($)
4. Average item price
5. Most expensive item
6. Cheapest item
7. Items in stock
8. Items with low stock

**Output**:
```
╔════════════════════════════════════════════╗
║      INVENTORY STATISTICS DASHBOARD        ║
╠════════════════════════════════════════════╣
Total Items:        15
Total Quantity:     250 units
Total Value:        $12,450.50
Average Price:      $450.20
Most Expensive:     $999.99 (iPhone)
Cheapest:           $29.99 (Cable)
In Stock Items:     12
Low Stock Items:    3
```

**Example**:
```java
manager.displayInventoryStatistics();
```

---

#### Helper Methods

##### findItemById()
```java
private Item findItemById(int itemId)
    throws ItemNotFoundException
```
**Purpose**: Internal method to locate item by ID

**Returns**: Item object if found

**Exceptions**:
- `ItemNotFoundException` - Item not found

---

##### displaySearchResults()
```java
private void displaySearchResults(List<Item> results)
```
**Purpose**: Format and display search results

**Parameters**:
- `results` (List<Item>): Items to display

---

## InventoryApp Class API

**Location**: `com.inventory.app.InventoryApp`  
**Purpose**: Console user interface and application controller

### Main Method

```java
public static void main(String[] args)
```
**Purpose**: Application entry point

**Flow**:
1. Initialize InventoryManager and Scanner
2. Display welcome message
3. Loop until user exits
4. Route user input to appropriate handlers
5. Catch exceptions and display errors

**Example**:
```bash
java -cp inventory-system-1.0.0-jar-with-dependencies.jar \
    com.inventory.app.InventoryApp
```

---

### Menu System

The application displays an 8-option menu:
```
╔════════════════════════════════════════╗
║   INVENTORY MANAGEMENT SYSTEM MENU    ║
╠════════════════════════════════════════╣
1. Add new item
2. Show all items
3. Update existing item
4. Search item by name
5. Delete item
6. View items by status
7. View inventory statistics
8. Exit
╚════════════════════════════════════════╝
```

---

### Operation Handlers

#### addNewItem()
```java
private static void addNewItem()
```
**Purpose**: Handler for menu option 1 - Add Item

**Input Flow**:
1. Read Item ID
2. Read Item Name
3. Read Quantity
4. Read Price
5. Read Low Stock Threshold
6. Create Item object
7. Call manager.addItem()

**Error Handling**:
- InputMismatchException - Invalid data type
- InvalidItemException - Duplicate ID or invalid data
- InvalidInventoryOperationException - Invalid values

**Example Flow**:
```
Enter Item ID: 1
Enter Item Name: Laptop
Enter Quantity: 10
Enter Price: 899.99
Enter Low Stock Threshold: 5
Item added successfully!
```

---

#### showAllItems()
```java
private static void showAllItems()
```
**Purpose**: Handler for menu option 2 - Show All Items

**Flow**:
1. Call manager.displayAllItems()
2. Display formatted table

---

#### updateExistingItem()
```java
private static void updateExistingItem()
```
**Purpose**: Handler for menu option 3 - Update Item

**Input Flow**:
1. Read Item ID to update
2. Read new name (or skip with empty input)
3. Read new quantity (or skip with -1)
4. Read new price (or skip with -1.0)
5. Call manager.updateItem()

**Error Handling**:
- ItemNotFoundException - Item not found
- InvalidInventoryOperationException - Invalid values

---

#### searchItem()
```java
private static void searchItem()
```
**Purpose**: Handler for menu option 4 - Search Item

**Input Flow**:
1. Read search term
2. Call manager.searchByName()
3. Display results

**Error Handling**:
- InvalidInventoryOperationException - No matches

---

#### deleteItem()
```java
private static void deleteItem()
```
**Purpose**: Handler for menu option 5 - Delete Item

**Input Flow**:
1. Read Item ID
2. Display item details
3. Confirm deletion (Y/N)
4. If confirmed, call manager.deleteItem()

**Confirmation Logic**:
```
Are you sure you want to delete this item? (Y/N):
Y - Proceed with deletion
N or other - Cancel operation
```

**Error Handling**:
- ItemNotFoundException - Item not found

---

#### viewItemStatus()
```java
private static void viewItemStatus()
```
**Purpose**: Handler for menu option 6 - View Items by Status

**Flow**:
1. Display status options (IN_STOCK, LOW_STOCK, OUT_OF_STOCK)
2. Read user selection
3. Call manager.displayItemsByStatus()

---

#### viewInventoryStatistics()
```java
private static void viewInventoryStatistics()
```
**Purpose**: Handler for menu option 7 - View Statistics

**Flow**:
1. Call manager.displayInventoryStatistics()
2. Display dashboard

---

## Exception Classes API

### 1. ItemNotFoundException

**Location**: `com.inventory.exception.ItemNotFoundException`

```java
public class ItemNotFoundException extends Exception
```

**Constructors**:
```java
public ItemNotFoundException(String message)
public ItemNotFoundException(String message, Throwable cause)
```

**Usage**:
```java
try {
    manager.deleteItem(999);  // ID doesn't exist
} catch (ItemNotFoundException e) {
    System.out.println(e.getMessage());
    // Output: "Item with ID 999 not found in inventory"
}
```

**Common Scenarios**:
- Delete non-existent item
- Update non-existent item
- Find non-existent item

---

### 2. InvalidItemException

**Location**: `com.inventory.exception.InvalidItemException`

```java
public class InvalidItemException extends Exception
```

**Constructors**:
```java
public InvalidItemException(String message)
public InvalidItemException(String message, Throwable cause)
```

**Thrown When**:
- Item object is null
- Item ID is duplicate
- Item name is empty
- Item data is invalid

**Usage**:
```java
try {
    Item item = null;
    manager.addItem(item);  // null item
} catch (InvalidItemException e) {
    System.out.println(e.getMessage());
    // Output: "Item cannot be null"
}
```

---

### 3. InvalidInventoryOperationException

**Location**: `com.inventory.exception.InvalidInventoryOperationException`

```java
public class InvalidInventoryOperationException extends Exception
```

**Constructors**:
```java
public InvalidInventoryOperationException(String message)
public InvalidInventoryOperationException(String message, Throwable cause)
```

**Thrown When**:
- Quantity is negative
- Price is negative or zero
- No search results found
- Empty inventory operation

**Usage**:
```java
try {
    manager.addItem(item);  // Invalid quantity/price
} catch (InvalidInventoryOperationException e) {
    System.out.println(e.getMessage());
    // Output: "Quantity cannot be negative"
}
```

---

## Usage Examples

### Example 1: Complete Inventory Setup

```java
InventoryManager manager = new InventoryManager();

// Add items
Item laptop = new Item(1, "Laptop", 10, 899.99, 5);
Item phone = new Item(2, "iPhone", 5, 499.99, 3);

manager.addItem(laptop);
manager.addItem(phone);

// Display all
manager.displayAllItems();

// Get statistics
manager.displayInventoryStatistics();
```

---

### Example 2: Search and Update

```java
try {
    // Search for items
    List<Item> results = manager.searchByName("phone");
    
    if (!results.isEmpty()) {
        // Update the item
        manager.updateItem(2, null, 8, -1.0);
        System.out.println("Item updated!");
    }
} catch (InvalidInventoryOperationException | ItemNotFoundException e) {
    System.out.println("Error: " + e.getMessage());
}
```

---

### Example 3: Status Filtering

```java
// Show low stock items
manager.displayItemsByStatus(ItemStatus.LOW_STOCK);

// Show out of stock items
manager.displayItemsByStatus(ItemStatus.OUT_OF_STOCK);
```

---

## Error Handling Guide

### Best Practices

1. **Always Catch Specific Exceptions**
```java
try {
    manager.addItem(item);
} catch (InvalidItemException e) {
    // Handle invalid item
} catch (InvalidInventoryOperationException e) {
    // Handle invalid operation
}
```

2. **Provide User Feedback**
```java
try {
    manager.deleteItem(id);
} catch (ItemNotFoundException e) {
    System.out.println("Item ID " + id + " does not exist.");
}
```

3. **Log Exception Details** (Future Enhancement)
```java
catch (Exception e) {
    logger.error("Operation failed", e);
    e.printStackTrace();
}
```

---

**Document Version**: 1.0  
**Last Updated**: December 22, 2025  
**Status**: Complete  
**Target Audience**: Developers, API Users
