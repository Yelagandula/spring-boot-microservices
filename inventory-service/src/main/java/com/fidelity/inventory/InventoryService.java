package com.fidelity.inventory;

import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

@Service
public class InventoryService {

    @Cacheable(value = "inventory", key = "#productId")
    public InventoryItem getInventory(String productId) {
        return inventoryRepository.findByProductId(productId)
            .orElseThrow(() -> new ProductNotFoundException(productId));
    }

    public void reserveStock(String productId, int quantity) {
        InventoryItem item = getInventory(productId);
        if (item.getQuantity() < quantity) {
            throw new InsufficientStockException(productId);
        }
        item.setQuantity(item.getQuantity() - quantity);
        inventoryRepository.save(item);
    }
}
