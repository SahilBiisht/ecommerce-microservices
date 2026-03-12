package com.ecommerce.inentory.mapper;


import com.ecommerce.inentory.dto.InventoryResponse;
import com.ecommerce.inentory.model.Inventory;

public class InventoryMapper {
    public static InventoryResponse toResponse(Inventory inventory) {
        InventoryResponse response = new InventoryResponse();
        response.setProductId(inventory.getProductId());
        response.setQuantity(inventory.getQuantity());
        response.setReservedQuantity(inventory.getReservedQuantity() == null ? 0 : inventory.getReservedQuantity());
        return response;
    }
}