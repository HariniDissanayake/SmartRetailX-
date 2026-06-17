package com.example.SE.assingmnet.inventory.dto;


public class DeductStockRequest {

    private String sku;
    private int quantity;

    public DeductStockRequest() {
    }

    public DeductStockRequest(String sku, int quantity) {
        this.sku = sku;
        this.quantity = quantity;
    }

    public String getSku() {
        return sku;
    }

    public void setSku(String sku) {
        this.sku = sku;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
}
