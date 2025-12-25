package com.inventory.model;

/**
 * Item class representing an inventory item
 */
public class Item {
    private int itemId;
    private String itemName;
    private int quantity;
    private double price;
    private int lowStockThreshold;
    private long createdDate;
    private long lastModifiedDate;

    /**
     * Constructor with basic parameters
     */
    public Item(int itemId, String itemName, int quantity, double price) {
        this.itemId = itemId;
        this.itemName = itemName;
        this.quantity = quantity;
        this.price = price;
        this.lowStockThreshold = 5; // Default threshold
        this.createdDate = System.currentTimeMillis();
        this.lastModifiedDate = System.currentTimeMillis();
    }

    /**
     * Constructor with all parameters including threshold
     */
    public Item(int itemId, String itemName, int quantity, double price, int lowStockThreshold) {
        this.itemId = itemId;
        this.itemName = itemName;
        this.quantity = quantity;
        this.price = price;
        this.lowStockThreshold = lowStockThreshold;
        this.createdDate = System.currentTimeMillis();
        this.lastModifiedDate = System.currentTimeMillis();
    }

    /**
     * Copy constructor
     */
    public Item(Item item) {
        this.itemId = item.itemId;
        this.itemName = item.itemName;
        this.quantity = item.quantity;
        this.price = item.price;
        this.lowStockThreshold = item.lowStockThreshold;
        this.createdDate = item.createdDate;
        this.lastModifiedDate = item.lastModifiedDate;
    }

    // Getters and Setters
    public int getItemId() {
        return itemId;
    }

    public void setItemId(int itemId) {
        this.itemId = itemId;
    }

    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
        this.lastModifiedDate = System.currentTimeMillis();
    }

    public int getLowStockThreshold() {
        return lowStockThreshold;
    }

    public void setLowStockThreshold(int lowStockThreshold) {
        this.lowStockThreshold = lowStockThreshold;
        this.lastModifiedDate = System.currentTimeMillis();
    }

    public long getCreatedDate() {
        return createdDate;
    }

    public long getLastModifiedDate() {
        return lastModifiedDate;
    }

    /**
     * Get the current status of the item
     * @return ItemStatus
     */
    public ItemStatus getStatus() {
        return ItemStatus.getStatus(quantity, lowStockThreshold);
    }

    /**
     * Get the total value of this item (quantity * price)
     * @return Total value
     */
    public double getTotalValue() {
        return quantity * price;
    }

    @Override
    public String toString() {
        return String.format("ID: %d | Name: %-20s | Quantity: %5d | Price: $%.2f | Status: %s", 
            itemId, itemName, quantity, price, getStatus().getDisplayName());
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Item item = (Item) obj;
        return itemId == item.itemId;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(itemId);
    }
}
