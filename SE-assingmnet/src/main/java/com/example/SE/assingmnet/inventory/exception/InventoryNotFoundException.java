package com.example.SE.assingmnet.inventory.exception;


public class InventoryNotFoundException extends RuntimeException {

    public InventoryNotFoundException(String message) {
        super(message);
    }
}
