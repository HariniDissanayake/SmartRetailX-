package com.example.SE.assingmnet.inventory.dto;



// DTO returned to clients instead of exposing the entity directly
public class InventoryResponse {

    private String productName;
    private String sku;
    private int quantityAvailable;
    private boolean lowStock;

    public InventoryResponse() {
    }

    public InventoryResponse(String productName, String sku, int quantityAvailable, boolean lowStock) {
        this.productName = productName;
        this.sku = sku;
        this.quantityAvailable = quantityAvailable;
        this.lowStock = lowStock;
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

    public boolean isLowStock() {
        return lowStock;
    }

    public void setLowStock(boolean lowStock) {
        this.lowStock = lowStock;
    }
}
