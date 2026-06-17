package com.example.SE.assingmnet.inventory.exception;


public class InsufficientStockException extends RuntimeException {

    public InsufficientStockException(String message) {
        super(message);
    }
}

