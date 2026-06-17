package com.example.SE.assingmnet.inventory.model;


import jakarta.persistence.*;

// Naming: Pascal case for classes, camelCase for variables (per best practices)
@Entity
@Table(name = "inventory_items")
public class InventoryItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String productName;
    private String sku;             // Stock Keeping Unit
    private int quantityAvailable;
    private int reorderThreshold;
    private boolean isActive;

    public InventoryItem() {
    }

    public InventoryItem(String productName, String sku, int quantityAvailable,
                         int reorderThreshold, boolean isActive) {
        this.productName = productName;
        this.sku = sku;
        this.quantityAvailable = quantityAvailable;
        this.reorderThreshold = reorderThreshold;
        this.isActive = isActive;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getSku() {
        return sku;
    }

    public void setSku(String sku) {
        this.sku = sku;
    }

    public int getQuantityAvailable() {
        return quantityAvailable;
    }

    public void setQuantityAvailable(int quantityAvailable) {
        this.quantityAvailable = quantityAvailable;
    }

    public int getReorderThreshold() {
        return reorderThreshold;
    }

    public void setReorderThreshold(int reorderThreshold) {
        this.reorderThreshold = reorderThreshold;
    }

    public boolean isActive() {
        return isActive;
    }

    public void setActive(boolean active) {
        this.isActive = active;
    }
}