package com.ecommerce.notification.kafka.consumer;

import com.ecommerce.notification.service.EmailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class PaymentProcessedConsumer {
    @Autowired
    private EmailService emailService;

//    @Autowired
//    private WhatsAppService whatsAppService;

    @KafkaListener(topics = "payment-processed" ,groupId = "notification-group")
    public void handlePaymentProcessed(PaymentProcessedEvent event)
    {
          emailService.handlePaymentEvent(event);
    }

    @KafkaListener(topics = "stock-low" ,groupId = "notification-group", containerFactory = "stockKafkaListenerContainerFactory")
    public void handleStockLow(StockLowEvent event)
    {
        emailService.handleStockLow(event);
    }


}
