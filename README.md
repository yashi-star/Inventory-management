# Inventory Management System

A console-based inventory management application built with Java 21 and Maven.

## Features

- **Add Items**: Add new items to the inventory with ID, name, quantity, and price
- **View Items**: Display all items currently in the inventory
- **Update Items**: Update existing items' information (name, quantity, price)
- **Exception Handling**: Comprehensive error handling with custom exceptions
- **Input Validation**: Validates all user inputs to ensure data integrity

## Project Structure

```
inventory-system/
├── pom.xml
└── src/
    ├── main/java/com/inventory/
    │   ├── app/
    │   │   └── InventoryApp.java (Main application entry point)
    │   ├── exception/
    │   │   ├── ItemNotFoundException.java
    │   │   ├── InvalidInventoryOperationException.java
    │   │   └── InvalidItemException.java
    │   ├── manager/
    │   │   └── InventoryManager.java (Business logic)
    │   └── model/
    │       └── Item.java (Data model)
    └── test/java/
```

## Requirements

- Java 21 or higher
- Maven 3.6.0 or higher

## Building the Project

### Navigate to project directory
```bash
cd inventory-system
```

### Build the project
```bash
mvn clean package
```

This will create two JAR files:
- `inventory-system-1.0.0.jar` - Regular JAR
- `inventory-system-1.0.0-jar-with-dependencies.jar` - Executable JAR with all dependencies

## Running the Application

### Method 1: Using Maven
```bash
mvn exec:java@run
```

### Method 2: Using Java directly
```bash
java -cp "target/inventory-system-1.0.0.jar" com.inventory.app.InventoryApp
```

### Method 3: Using the JAR with dependencies
```bash
java -jar target/inventory-system-1.0.0-jar-with-dependencies.jar
```

## Application Menu

Upon running the application, you'll see the main menu with the following options:

```
1. Add New Item to Inventory
2. Show All Items in Inventory
3. Update Existing Item
4. Exit Application
```

### Option 1: Add New Item
- Enter Item ID (must be unique and greater than 0)
- Enter Item Name (cannot be empty)
- Enter Quantity (must be non-negative)
- Enter Price (must be non-negative)

### Option 2: Show All Items
- Displays all items currently in inventory in a formatted table
- Shows total item count

### Option 3: Update Existing Item
- Enter the ID of the item to update
- You can selectively update name, quantity, and/or price
- Press Enter to skip a field and keep the current value

## Exception Handling

The application includes comprehensive exception handling:

### Custom Exceptions

1. **ItemNotFoundException**
   - Thrown when an item with the specified ID is not found

2. **InvalidItemException**
   - Thrown when item data is invalid (null ID, duplicate ID, empty name, etc.)

3. **InvalidInventoryOperationException**
   - Thrown for invalid operations (negative values, empty inventory, etc.)

### Error Messages

All errors are caught and displayed with clear, user-friendly messages:
- ❌ Error messages for invalid operations
- ⚠️ Warning messages for empty inventory
- ✅ Success messages for completed operations

## Input Validation

The application validates:
- **Item ID**: Must be positive integer, must be unique
- **Item Name**: Cannot be empty or null
- **Quantity**: Must be non-negative integer
- **Price**: Must be non-negative number
- **User Input**: Must match expected data type (NumberFormatException handling)

## Example Usage

```
1. Add Item:
   - ID: 101
   - Name: Laptop
   - Quantity: 5
   - Price: 999.99

2. View Inventory:
   - Displays all items with their details

3. Update Item:
   - Update Laptop quantity from 5 to 3
   - Update Laptop price to 899.99

4. Exit Application
```

## Technologies Used

- **Language**: Java 21
- **Build Tool**: Maven 3.11.0
- **Compilation Target**: Java 21

## Version Information

- **Project Version**: 1.0.0
- **Java Version**: 21
- **Maven Compiler Plugin**: 3.11.0

## Author Notes

This is a demonstration project showcasing:
- Object-oriented programming principles
- Exception handling best practices
- Maven project structure
- Console-based user interface design
- Input validation and error handling
- Use of collections (ArrayList)

## Future Enhancements

Possible improvements for future versions:
- Database persistence
- File-based storage (CSV/JSON)
- Search and filter functionality
- Delete item functionality
- Inventory reports and analytics
- Unit tests with JUnit
- Logging with SLF4J/Log4j

## License

This project is provided as-is for educational purposes.
