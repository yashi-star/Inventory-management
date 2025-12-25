# Development Guide - Inventory Management System

## Table of Contents
1. [Development Environment Setup](#development-environment-setup)
2. [Code Structure & Organization](#code-structure--organization)
3. [Coding Standards](#coding-standards)
4. [Adding New Features](#adding-new-features)
5. [Testing Strategy](#testing-strategy)
6. [Performance Optimization](#performance-optimization)
7. [Common Extension Scenarios](#common-extension-scenarios)
8. [Debugging & Troubleshooting](#debugging--troubleshooting)
9. [Version Control](#version-control)

---

## Development Environment Setup

### 1. IDE Configuration

#### IntelliJ IDEA Configuration

**Project Setup**:
1. Open project in IntelliJ
2. Configure JDK 21:
   - File → Project Structure → Project
   - Set Project SDK to Java 21
3. Configure Maven:
   - File → Settings → Build, Execution, Deployment → Build Tools → Maven
   - Maven home directory: Auto-detected or set to Maven installation
4. Code Style:
   - File → Settings → Editor → Code Style → Java
   - Line length: 100 characters
   - Indentation: 4 spaces

**Run Configuration**:
```
Name: InventoryApp
Main class: com.inventory.app.InventoryApp
Working directory: $PROJECT_DIR$
```

#### Eclipse IDE Configuration

1. **Java Compiler**:
   - Window → Preferences → Java → Compiler
   - Set compiler compliance to 21
2. **Maven Configuration**:
   - Window → Preferences → Maven → User Settings
   - Verify Maven installation
3. **Code Formatter**:
   - Window → Preferences → Java → Code Style → Formatter
   - Edit → Line length: 100

#### VS Code Configuration

**extensions.json**:
```json
{
  "recommendations": [
    "vscjava.extension-pack-for-java",
    "vscjava.vscode-maven",
    "microsoft.vscode-spotless-java"
  ]
}
```

**settings.json**:
```json
{
  "editor.formatOnSave": true,
  "editor.defaultFormatter": "redhat.java",
  "[java]": {
    "editor.defaultFormatter": "redhat.java",
    "editor.formatOnSave": true
  }
}
```

---

### 2. Local Development Setup

Create a local development workspace:

```powershell
# Create development directory
mkdir C:\dev\inventory-system
cd C:\dev\inventory-system

# Clone or copy project
git clone <repository-url> .

# Or extract from archive
Expand-Archive inventory-system.zip

# Install dependencies
mvn clean install

# Verify setup
mvn exec:java
```

---

## Code Structure & Organization

### 1. Package Organization

```
com.inventory
├── app              # User Interface Layer
│   └── InventoryApp.java
├── manager          # Business Logic Layer
│   └── InventoryManager.java
├── model            # Data Model Layer
│   ├── Item.java
│   └── ItemStatus.java
└── exception        # Exception Layer
    ├── ItemNotFoundException.java
    ├── InvalidItemException.java
    └── InvalidInventoryOperationException.java
```

### 2. Layer Responsibilities

**Presentation Layer (app)**
- Handles user input/output
- Routes user actions to business logic
- No business logic, only UI concerns

**Business Logic Layer (manager)**
- Implements inventory operations
- Validates data and operations
- Manages inventory state

**Model Layer (model)**
- Defines data structures
- Represents domain concepts
- No logic, only data

**Exception Layer (exception)**
- Custom exception types
- Error information
- Enables specific error handling

### 3. Current Class Diagram

```
┌─────────────────────────────────────┐
│      InventoryApp (Main UI)         │
│  - main()                           │
│  - addNewItem()                     │
│  - showAllItems()                   │
│  - updateExistingItem()             │
│  - searchItem()                     │
│  - deleteItem()                     │
│  - viewItemStatus()                 │
│  - viewInventoryStatistics()        │
└────────────┬────────────────────────┘
             │ uses
             ▼
┌─────────────────────────────────────┐
│    InventoryManager (Business)      │
│  - addItem()                        │
│  - updateItem()                     │
│  - deleteItem()                     │
│  - searchByName()                   │
│  - displayAllItems()                │
│  - displayItemsByStatus()           │
│  - displayInventoryStatistics()     │
└────────────┬────────────────────────┘
             │ manages
             ▼
┌─────────────────────────────────────┐
│      Item (Model)                   │
│  - itemId                           │
│  - itemName                         │
│  - quantity                         │
│  - price                            │
│  - lowStockThreshold                │
│  - createdDate                      │
│  - lastModifiedDate                 │
├─────────────────────────────────────┤
│  - getStatus(): ItemStatus          │
│  - getTotalValue(): double          │
│  - getters/setters                  │
└──────────────┬──────────────────────┘
               │ uses
               ▼
┌─────────────────────────────────────┐
│    ItemStatus (Enum)                │
│  - IN_STOCK                         │
│  - LOW_STOCK                        │
│  - OUT_OF_STOCK                     │
└─────────────────────────────────────┘
```

---

## Coding Standards

### 1. Naming Conventions

**Classes**:
```java
// ✅ Good
public class InventoryManager { }
public class ItemNotFoundException { }

// ❌ Bad
public class inventory_manager { }
public class itemnotfound { }
```

**Methods**:
```java
// ✅ Good
public void addItem(Item item) { }
public int getQuantity() { }
public void updateExistingItem() { }

// ❌ Bad
public void add_item(Item item) { }
public int getqty() { }
public void update() { }
```

**Variables**:
```java
// ✅ Good
int lowStockThreshold;
String itemName;
double totalValue;

// ❌ Bad
int low_threshold;
String name;
double total_val;
```

**Constants**:
```java
// ✅ Good
private static final int DEFAULT_THRESHOLD = 5;
private static final String SUCCESS_MESSAGE = "Item added successfully";

// ❌ Bad
private static final int DEFAULT_THRESHOLD = 5; // OK but could be more descriptive
private static final int deft = 5; // Bad name
```

### 2. Code Formatting

**Indentation**: 4 spaces
```java
public void methodName() {
    if (condition) {
        doSomething();
    }
}
```

**Line Length**: Maximum 100 characters
```java
// ✅ Good
String longMessage = "This is a long message that is broken " +
                     "across multiple lines";

// ❌ Bad (>100 chars)
String longMessage = "This is a very long message that exceeds the maximum line length and should be broken into multiple lines";
```

**Brace Style**: Egyptian brackets (Java standard)
```java
public void method() {
    if (condition) {
        action();
    }
}
```

### 3. Javadoc Standards

**Class Documentation**:
```java
/**
 * Represents a single item in the inventory with tracking information.
 * Includes properties for identification, quantity, pricing, and status.
 * 
 * @author Development Team
 * @version 1.0
 */
public class Item {
    // ...
}
```

**Method Documentation**:
```java
/**
 * Searches for items by name using case-insensitive partial matching.
 *
 * @param itemName the search term (case-insensitive)
 * @return List of Item objects matching the search term
 * @throws InvalidInventoryOperationException if no items are found
 */
public List<Item> searchByName(String itemName) 
    throws InvalidInventoryOperationException {
    // ...
}
```

**Field Documentation**:
```java
/** Unique identifier for the item */
private int itemId;

/** Current quantity in stock */
private int quantity;
```

### 4. Exception Handling

**✅ Correct Exception Handling**:
```java
try {
    manager.addItem(item);
} catch (InvalidItemException e) {
    logger.error("Failed to add item: " + e.getMessage(), e);
    System.out.println("Error: " + e.getMessage());
} catch (InvalidInventoryOperationException e) {
    logger.error("Invalid operation: " + e.getMessage(), e);
    System.out.println("Operation failed: " + e.getMessage());
}
```

**❌ Poor Exception Handling**:
```java
// Never catch Exception broadly
try {
    manager.addItem(item);
} catch (Exception e) {
    e.printStackTrace();  // Don't just print stack trace
}

// Never ignore exceptions
try {
    manager.addItem(item);
} catch (Exception e) {
    // Silent failure - bad!
}
```

### 5. Input Validation

**Pattern**:
```java
// Validate before using
private void validateItem(Item item) throws InvalidItemException {
    if (item == null) {
        throw new InvalidItemException("Item cannot be null");
    }
    if (item.getItemName() == null || item.getItemName().isEmpty()) {
        throw new InvalidItemException("Item name cannot be empty");
    }
    if (item.getQuantity() < 0) {
        throw new InvalidItemException("Quantity cannot be negative");
    }
    if (item.getPrice() <= 0) {
        throw new InvalidItemException("Price must be positive");
    }
}
```

---

## Adding New Features

### Scenario 1: Add New Item Property

**Requirements**: Track item category/type

**Steps**:

**1. Modify Item.java**
```java
public class Item {
    private String category;  // NEW FIELD
    
    // Add to constructor
    public Item(int itemId, String itemName, int quantity, 
                double price, String category) {
        this.itemId = itemId;
        this.itemName = itemName;
        this.quantity = quantity;
        this.price = price;
        this.category = category;  // NEW
        this.createdDate = System.currentTimeMillis();
        this.lastModifiedDate = System.currentTimeMillis();
    }
    
    // Add getter/setter
    public String getCategory() {
        return category;
    }
    
    public void setCategory(String category) {
        this.category = category;
        this.lastModifiedDate = System.currentTimeMillis();
    }
    
    // Update toString
    @Override
    public String toString() {
        return String.format("Item{ID=%d, Name='%s', Category='%s', Qty=%d, Price=$%.2f, Status=%s, Value=$%.2f}",
                itemId, itemName, category, quantity, price, getStatus(), getTotalValue());
    }
}
```

**2. Update InventoryApp.java**
```java
private static void addNewItem() {
    System.out.print("Enter Item Category: ");
    String category = scanner.nextLine().trim();  // NEW INPUT
    
    Item newItem = new Item(itemId, itemName, quantity, price, category);  // Include category
    // ...
}
```

**3. Update Menu Display**
```java
System.out.println("ID | Name | Category | Quantity | Price | Status | Value");
```

---

### Scenario 2: Add Search by Category Feature

**Requirements**: Search items by category

**Steps**:

**1. Add Method to InventoryManager.java**
```java
/**
 * Searches for items by category.
 * 
 * @param category the category to search for
 * @return List of items matching the category
 * @throws InvalidInventoryOperationException if no matches found
 */
public List<Item> searchByCategory(String category) 
    throws InvalidInventoryOperationException {
    
    if (category == null || category.isEmpty()) {
        throw new InvalidInventoryOperationException("Category cannot be empty");
    }
    
    List<Item> results = new ArrayList<>();
    String searchTerm = category.toLowerCase();
    
    for (Item item : items) {
        if (item.getCategory().toLowerCase().contains(searchTerm)) {
            results.add(new Item(item));  // Defensive copy
        }
    }
    
    if (results.isEmpty()) {
        throw new InvalidInventoryOperationException(
            "No items found for category: " + category
        );
    }
    
    return results;
}
```

**2. Add Handler in InventoryApp.java**
```java
private static void searchByCategory() {
    System.out.print("Enter Category to Search: ");
    String category = scanner.nextLine().trim();
    
    try {
        List<Item> results = inventoryManager.searchByCategory(category);
        inventoryManager.displaySearchResults(results);
    } catch (InvalidInventoryOperationException e) {
        System.out.println("❌ " + e.getMessage());
    }
}
```

**3. Update Menu**
```java
// In main() menu switch
case 9:
    searchByCategory();
    break;
```

---

### Scenario 3: Add Persistence (File-based)

**Requirements**: Save/load inventory from file

**Steps**:

**1. Create PersistenceManager.java**
```java
public class PersistenceManager {
    private static final String DATA_FILE = "inventory.dat";
    
    /**
     * Save inventory to file (JSON format)
     */
    public static void saveInventory(List<Item> items) {
        try {
            // Use JSON library (e.g., Gson, Jackson)
            // Serialize items to JSON and write to file
        } catch (IOException e) {
            System.err.println("Failed to save inventory: " + e.getMessage());
        }
    }
    
    /**
     * Load inventory from file
     */
    public static List<Item> loadInventory() {
        try {
            // Read JSON file and deserialize items
        } catch (IOException e) {
            System.err.println("Failed to load inventory: " + e.getMessage());
        }
        return new ArrayList<>();
    }
}
```

**2. Add Dependency to pom.xml**
```xml
<dependency>
    <groupId>com.google.code.gson</groupId>
    <artifactId>gson</artifactId>
    <version>2.10.1</version>
</dependency>
```

**3. Update InventoryApp startup**
```java
public static void main(String[] args) {
    // Load inventory on startup
    List<Item> savedItems = PersistenceManager.loadInventory();
    for (Item item : savedItems) {
        try {
            inventoryManager.addItem(item);
        } catch (Exception e) {
            System.err.println("Failed to load item: " + e.getMessage());
        }
    }
    
    // ... existing code ...
    
    // Save inventory on exit
    PersistenceManager.saveInventory(inventoryManager.getAllItems());
}
```

---

## Testing Strategy

### 1. Unit Testing Framework

Add JUnit 5 to pom.xml:
```xml
<dependency>
    <groupId>org.junit.jupiter</groupId>
    <artifactId>junit-jupiter</artifactId>
    <version>5.9.2</version>
    <scope>test</scope>
</dependency>
```

### 2. Test Structure

```
src/test/java/com/inventory/
├── model/
│   ├── ItemTest.java
│   └── ItemStatusTest.java
├── manager/
│   └── InventoryManagerTest.java
└── exception/
    └── ExceptionTest.java
```

### 3. Example Unit Tests

**ItemTest.java**:
```java
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ItemTest {
    
    @Test
    public void testItemCreation() {
        Item item = new Item(1, "Laptop", 10, 899.99);
        assertEquals(1, item.getItemId());
        assertEquals("Laptop", item.getItemName());
        assertEquals(10, item.getQuantity());
        assertEquals(899.99, item.getPrice());
    }
    
    @Test
    public void testGetStatus() {
        Item item = new Item(1, "Item", 15, 100, 10);
        assertEquals(ItemStatus.IN_STOCK, item.getStatus());
        
        item.setQuantity(5);
        assertEquals(ItemStatus.LOW_STOCK, item.getStatus());
        
        item.setQuantity(0);
        assertEquals(ItemStatus.OUT_OF_STOCK, item.getStatus());
    }
    
    @Test
    public void testGetTotalValue() {
        Item item = new Item(1, "Item", 10, 50.0);
        assertEquals(500.0, item.getTotalValue());
    }
}
```

**InventoryManagerTest.java**:
```java
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class InventoryManagerTest {
    
    private InventoryManager manager;
    
    @BeforeEach
    public void setUp() {
        manager = new InventoryManager();
    }
    
    @Test
    public void testAddItem() throws Exception {
        Item item = new Item(1, "Test Item", 10, 50.0);
        manager.addItem(item);
        // Verify item was added
        assertDoesNotThrow(() -> manager.searchByName("Test Item"));
    }
    
    @Test
    public void testDuplicateItemId() throws Exception {
        Item item1 = new Item(1, "Item1", 10, 50.0);
        Item item2 = new Item(1, "Item2", 10, 50.0);
        
        manager.addItem(item1);
        assertThrows(InvalidItemException.class, () -> manager.addItem(item2));
    }
    
    @Test
    public void testSearchByName() throws Exception {
        Item item = new Item(1, "Laptop Computer", 10, 999.99);
        manager.addItem(item);
        
        List<Item> results = manager.searchByName("laptop");
        assertEquals(1, results.size());
    }
}
```

### 4. Run Tests

```bash
# Run all tests
mvn test

# Run specific test class
mvn test -Dtest=ItemTest

# Run specific test method
mvn test -Dtest=ItemTest#testGetStatus

# Generate coverage report
mvn test jacoco:report
```

---

## Performance Optimization

### 1. Current Complexity Analysis

| Operation | Current | Optimized |
|-----------|---------|-----------|
| Add Item | O(n) | O(1) with HashMap |
| Find Item | O(n) | O(1) with HashMap |
| Search | O(n) | O(n) - unavoidable |
| Delete | O(n) | O(1) with HashMap |
| Get All | O(1) | O(1) |

### 2. Optimization Opportunity 1: Indexing

Add HashMap for O(1) lookups:

```java
public class InventoryManager {
    private List<Item> items = new ArrayList<>();
    private Map<Integer, Integer> idIndex = new HashMap<>();  // NEW: ID -> List index
    
    public void addItem(Item item) throws Exception {
        // ... validation ...
        items.add(new Item(item));
        idIndex.put(item.getItemId(), items.size() - 1);  // Index ID
    }
    
    private Item findItemById(int itemId) throws ItemNotFoundException {
        Integer index = idIndex.get(itemId);  // O(1) instead of O(n)
        if (index == null) {
            throw new ItemNotFoundException("Item not found");
        }
        return items.get(index);
    }
}
```

### 3. Optimization Opportunity 2: Caching

Cache expensive calculations:

```java
public class InventoryManager {
    private double cachedTotalValue = 0;
    private boolean cacheInvalid = true;
    
    public double getTotalInventoryValue() {
        if (cacheInvalid) {
            cachedTotalValue = items.stream()
                .mapToDouble(Item::getTotalValue)
                .sum();
            cacheInvalid = false;
        }
        return cachedTotalValue;
    }
    
    private void invalidateCache() {
        cacheInvalid = true;
    }
}
```

### 4. Optimization Opportunity 3: Pagination

For large inventories:

```java
public List<Item> getAllItemsPaginated(int pageNum, int pageSize) {
    int start = pageNum * pageSize;
    int end = Math.min(start + pageSize, items.size());
    
    return items.subList(start, end).stream()
        .map(Item::new)
        .collect(Collectors.toList());
}
```

---

## Common Extension Scenarios

### Extension 1: Add Multi-language Support

```java
// Create messages_en.properties
# English
menu.add=Add new item
menu.show=Show all items

// messages_fr.properties
# French
menu.add=Ajouter un nouvel article
menu.show=Afficher tous les articles

// Use in code
ResourceBundle messages = ResourceBundle.getBundle("messages", locale);
System.out.println(messages.getString("menu.add"));
```

### Extension 2: Add Logging

```java
// Add SLF4J dependency
<dependency>
    <groupId>org.slf4j</groupId>
    <artifactId>slf4j-api</artifactId>
    <version>2.0.5</version>
</dependency>

// Use in code
private static final Logger logger = LoggerFactory.getLogger(InventoryManager.class);

public void addItem(Item item) throws Exception {
    logger.info("Adding item: {}", item.getItemId());
    // ...
    logger.debug("Item added successfully");
}
```

### Extension 3: Add REST API (Spring Boot)

```xml
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-web</artifactId>
    <version>3.0.0</version>
</dependency>
```

```java
@RestController
@RequestMapping("/api/items")
public class ItemController {
    
    @GetMapping
    public List<Item> getAllItems() {
        return inventoryManager.getAllItems();
    }
    
    @PostMapping
    public ResponseEntity<?> addItem(@RequestBody Item item) {
        try {
            inventoryManager.addItem(item);
            return ResponseEntity.ok("Item added");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}
```

---

## Debugging & Troubleshooting

### 1. Enable Debug Output

```java
// In InventoryApp.java
private static final boolean DEBUG = true;

private static void debugLog(String message) {
    if (DEBUG) {
        System.out.println("[DEBUG] " + message);
    }
}
```

### 2. Common Debugging Scenarios

**Scenario 1: Item not being added**
```java
public void addItem(Item item) throws Exception {
    debugLog("Adding item: " + item.getItemId());
    debugLog("Item name: " + item.getItemName());
    
    if (findItemById(item.getItemId()) != null) {
        debugLog("Duplicate ID found!");
        throw new InvalidItemException("Duplicate ID");
    }
    
    items.add(new Item(item));
    debugLog("Item added successfully");
}
```

**Scenario 2: Search returning no results**
```java
public List<Item> searchByName(String itemName) throws Exception {
    debugLog("Searching for: " + itemName);
    debugLog("Total items: " + items.size());
    
    List<Item> results = new ArrayList<>();
    String searchTerm = itemName.toLowerCase();
    
    for (Item item : items) {
        debugLog("Checking item: " + item.getItemName());
        if (item.getItemName().toLowerCase().contains(searchTerm)) {
            debugLog("Match found!");
            results.add(new Item(item));
        }
    }
    
    debugLog("Results: " + results.size());
    return results;
}
```

### 3. Debugging Tools

**IntelliJ Debugger**:
1. Set breakpoint (click line number)
2. Run → Debug 'InventoryApp'
3. Step through code (F10 = step over, F11 = step into)
4. Inspect variables in Variables panel

**System.out Debugging**:
```java
System.out.println("DEBUG: Current state = " + variable);
```

**Logging Framework** (recommended):
```java
logger.debug("Current inventory size: {}", items.size());
logger.info("Item successfully added: {}", item.getItemId());
logger.error("Failed to process item", exception);
```

---

## Version Control

### 1. Git Workflow

```bash
# Clone repository
git clone <repo-url>
cd inventory-system

# Create feature branch
git checkout -b feature/add-category-field

# Make changes
# Edit Item.java, InventoryManager.java, etc.

# Stage changes
git add src/

# Commit changes
git commit -m "feat: Add category field to Item model

- Add category property to Item class
- Update constructors and getters/setters
- Update display methods to show category"

# Push changes
git push origin feature/add-category-field

# Create Pull Request on GitHub
# - Review code
# - Merge to main
```

### 2. Commit Message Convention

```
<type>(<scope>): <subject>

<body>

<footer>

Types: feat, fix, docs, style, refactor, test, chore
Scope: model, manager, app, exception, build
Subject: Imperative mood, lowercase
Body: Detailed explanation of changes
Footer: Closing references (#123)
```

### 3. Branch Naming

```
feature/description        Feature branches
bugfix/description         Bug fixes
docs/description          Documentation
refactor/description      Code refactoring
```

---

**Document Version**: 1.0  
**Last Updated**: December 22, 2025  
**Status**: Complete  
**Target Audience**: Developers, Contributors
