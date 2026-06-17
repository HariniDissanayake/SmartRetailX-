package com.example.SE.assingmnet.inventory.service;


import com.example.SE.assingmnet.inventory.dto.InventoryResponse;
import com.example.SE.assingmnet.inventory.exception.InsufficientStockException;
import com.example.SE.assingmnet.inventory.exception.InvalidQuantityException;
import com.example.SE.assingmnet.inventory.exception.InventoryNotFoundException;
import com.example.SE.assingmnet.inventory.mapper.InventoryMapper;
import com.example.SE.assingmnet.inventory.model.InventoryItem;
import com.example.SE.assingmnet.inventory.repository.InventoryRepository;
import org.springframework.stereotype.Service;

@Service
public class InventoryService {

    private final InventoryRepository _inventoryRepository;
    private static final int MIN_QUANTITY = 0;

    public InventoryService(InventoryRepository inventoryRepository) {
        this._inventoryRepository = inventoryRepository;
    }

    // Method name clearly states what it does
    public InventoryItem getInventoryBySku(String sku) {
        return _inventoryRepository.findBySku(sku)
                .orElseThrow(() -> new InventoryNotFoundException(
                        "Product not found for SKU: " + sku));
    }

    public InventoryResponse getInventoryResponseBySku(String sku) {
        InventoryItem item = getInventoryBySku(sku);
        return InventoryMapper.toResponse(item);
    }

    // Single responsibility: only deducts stock
    public void deductStock(String sku, int quantity) {
        if (quantity <= MIN_QUANTITY) {
            throw new InvalidQuantityException(
                    "Quantity must be greater than zero. Received: " + quantity);
        }

        InventoryItem item = getInventoryBySku(sku);

        if (item.getQuantityAvailable() < quantity) {
            throw new InsufficientStockException(
                    "Insufficient stock for SKU: " + sku +
                            ". Available: " + item.getQuantityAvailable() +
                            ", Requested: " + quantity);
        }

        item.setQuantityAvailable(item.getQuantityAvailable() - quantity);
        _inventoryRepository.save(item);

        checkAndTriggerReorder(item);
    }

    // Single responsibility: only adds stock (e.g., supplier restock)
    public void addStock(String sku, int quantity) {
        if (quantity <= MIN_QUANTITY) {
            throw new InvalidQuantityException(
                    "Quantity must be greater than zero. Received: " + quantity);
        }

        InventoryItem item = getInventoryBySku(sku);
        item.setQuantityAvailable(item.getQuantityAvailable() + quantity);
        _inventoryRepository.save(item);
    }

    // Separate method for single job: reorder check
    private void checkAndTriggerReorder(InventoryItem item) {
        if (item.getQuantityAvailable() <= item.getReorderThreshold()) {
            System.out.println("ALERT: Reorder required for SKU: " + item.getSku());
        }
    }
}