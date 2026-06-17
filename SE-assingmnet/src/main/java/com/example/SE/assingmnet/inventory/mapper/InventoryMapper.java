package com.example.SE.assingmnet.inventory.mapper;


import com.example.SE.assingmnet.inventory.dto.InventoryResponse;
import com.example.SE.assingmnet.inventory.model.InventoryItem;

// Single responsibility: converts between Entity and DTO
public class InventoryMapper {

    public static InventoryResponse toResponse(InventoryItem item) {
        boolean isLowStock = item.getQuantityAvailable() <= item.getReorderThreshold();

        return new InventoryResponse(
                item.getProductName(),
                item.getSku(),
                item.getQuantityAvailable(),
                isLowStock
        );
    }
}