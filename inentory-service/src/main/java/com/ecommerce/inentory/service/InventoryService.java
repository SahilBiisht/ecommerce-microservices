package com.ecommerce.inentory.service;

import com.ecommerce.inentory.dto.InventoryRequest;
import com.ecommerce.inentory.model.Inventory;

public interface InventoryService {
    Inventory addStock(InventoryRequest request);

    boolean checkStock(String productId, Integer quantity);

    void reduceStock(String productId, Integer quantity);
}
