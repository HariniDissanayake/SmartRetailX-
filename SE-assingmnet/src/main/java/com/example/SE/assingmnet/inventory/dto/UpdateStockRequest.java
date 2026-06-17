package com.example.SE.assingmnet.inventory.dto;


// Used when restocking inventory (e.g., supplier delivery)
public class UpdateStockRequest {

    private String sku;
    private int quantityToAdd;

    public UpdateStockRequest() {
    }

    public UpdateStockRequest(String sku, int quantityToAdd) {
        this.sku = sku;
        this.quantityToAdd = quantityToAdd;
    }

    public String getSku() {
        return sku;
    }

    public void setSku(String sku) {
        this.sku = sku;
    }

    public int getQuantityToAdd() {
        return quantityToAdd;
    }

    public void setQuantityToAdd(int quantityToAdd) {
        this.quantityToAdd = quantityToAdd;
    }
}
