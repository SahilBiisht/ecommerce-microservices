package com.ecommerce.inentory.service.impl;

import com.ecommerce.inentory.dto.InventoryRequest;
import com.ecommerce.inentory.kafka.InventoryEventProducer;
import com.ecommerce.inentory.model.Inventory;
import com.ecommerce.inentory.repository.InventoryRepository;
import com.ecommerce.inentory.service.InventoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;

@Service
public class InventoryServiceImpl implements InventoryService {

    @Autowired
    private InventoryRepository repository;

    @Autowired
    private InventoryEventProducer producer;

    @Override
    public Inventory addStock(InventoryRequest request) {

        Inventory inventory = repository.findByProductId(request.getProductId()).orElse(new Inventory());
        inventory.setProductId(request.getProductId());
        int existing = inventory.getQuantity() == null ? 0 : inventory.getQuantity();
        inventory.setQuantity(existing + request.getQuantity());
        int reservedQuantity = inventory.getReservedQuantity() ==null ? inventory.getQuantity() - 5 : inventory.getReservedQuantity();
        inventory.setReservedQuantity(reservedQuantity);
        inventory.setUpdatedAt(LocalDateTime.now());
        repository.save(inventory);
        return inventory;
    }

    @Override
    public boolean checkStock(String productId, Integer quantity) {
        Inventory inventory = repository.findByProductId(productId).orElseThrow(() -> new RuntimeException("Inventory not found"));
        int reserved = inventory.getReservedQuantity() == null ? 0 : inventory.getReservedQuantity();
        return (inventory.getQuantity() - reserved) >= quantity;
    }

    @Override
    public void reduceStock(String productId, Integer quantity) {

        Inventory inventory = repository.findByProductId(productId).orElseThrow(() -> new RuntimeException("Inventory not found"));

        inventory.setQuantity(inventory.getQuantity() - quantity);
        repository.save(inventory);
        System.out.println("repo save");

        // If stock is low, publish event
        if(inventory.getQuantity() < 5 || inventory.getQuantity() - inventory.getReservedQuantity() <5){
            System.out.println("inside if < 5");
            producer.sendStockLowEvent(productId, inventory.getQuantity());
        }
    }
}