package com.ecommerce.inentory.kafka;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;



@Service
public class InventoryEventProducer {
    @Autowired
    private KafkaTemplate<String , Object> kafkaTemplate;
    public void sendStockLowEvent(String productId , Integer quantity)
    {
        StockLowEvent stockLowEvent =new StockLowEvent();
        stockLowEvent.setProductId(productId);
        stockLowEvent.setRemaining(quantity);
//        kafkaTemplate.send("stock-low" , stockLowEvent);
        System.out.println("Sending StockLowEvent: " + stockLowEvent);
        kafkaTemplate.send("stock-low", stockLowEvent);
    }
}
