package com.ecommerce.inentory.kafka;

import com.ecommerce.inentory.service.InventoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
public class OrderEventConsumer {
    @Autowired
     private InventoryService inventoryService;

    @KafkaListener(topics = "order-created" , groupId = "inventory-group")
    public void consume(OrderEventCreated event)
    {
        inventoryService.reduceStock(event.getProductId() , event.getQuantity());
    }
}
