package com.inventory.model;

/**
 * Enum representing the status of an item in inventory
 */
public enum ItemStatus {
    IN_STOCK("In Stock", "✓"),
    LOW_STOCK("Low Stock", "⚠"),
    OUT_OF_STOCK("Out of Stock", "✗");

    private final String displayName;
    private final String symbol;

    /**
     * Constructor for ItemStatus enum
     * @param displayName The display name of the status
     * @param symbol The symbol representing the status
     */
    ItemStatus(String displayName, String symbol) {
        this.displayName = displayName;
        this.symbol = symbol;
    }

    /**
     * Get the display name
     * @return The display name
     */
    public String getDisplayName() {
        return displayName;
    }

    /**
     * Get the symbol
     * @return The symbol
     */
    public String getSymbol() {
        return symbol;
    }

    /**
     * Get status based on quantity and threshold
     * @param quantity Current quantity
     * @param threshold Low stock threshold
     * @return The status
     */
    public static ItemStatus getStatus(int quantity, int threshold) {
        if (quantity == 0) {
            return OUT_OF_STOCK;
        } else if (quantity <= threshold) {
            return LOW_STOCK;
        } else {
            return IN_STOCK;
        }
    }
}
