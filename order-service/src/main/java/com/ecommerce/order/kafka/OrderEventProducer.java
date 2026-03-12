package com.ecommerce.order.kafka;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class OrderEventProducer {

    private static final String TOPIC = "order-created";
    private final KafkaTemplate<String, OrderEventCreated> kafkaTemplate;
    public OrderEventProducer(KafkaTemplate<String, OrderEventCreated> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }
    public void sendOrderCreatedEvent(OrderEventCreated event) {
        kafkaTemplate.send(TOPIC, event);
    }
}
