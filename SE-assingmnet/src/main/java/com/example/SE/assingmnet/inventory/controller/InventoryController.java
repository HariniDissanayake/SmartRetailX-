package com.example.SE.assingmnet.inventory.controller;

import com.example.SE.assingmnet.inventory.dto.DeductStockRequest;
import com.example.SE.assingmnet.inventory.dto.InventoryResponse;
import com.example.SE.assingmnet.inventory.dto.UpdateStockRequest;
import com.example.SE.assingmnet.inventory.service.InventoryService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/inventory")
public class InventoryController {

    private final InventoryService _inventoryService;

    public InventoryController(InventoryService inventoryService) {
        this._inventoryService = inventoryService;
    }

    @GetMapping("/{sku}")
    public ResponseEntity<InventoryResponse> getInventory(@PathVariable String sku) {
        InventoryResponse response = _inventoryService.getInventoryResponseBySku(sku);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/deduct")
    public ResponseEntity<String> deductStock(@RequestBody DeductStockRequest request) {
        _inventoryService.deductStock(request.getSku(), request.getQuantity());
        return ResponseEntity.ok("Stock deducted successfully.");
    }

    @PostMapping("/restock")
    public ResponseEntity<String> restock(@RequestBody UpdateStockRequest request) {
        _inventoryService.addStock(request.getSku(), request.getQuantityToAdd());
        return ResponseEntity.ok("Stock updated successfully.");
    }
}
