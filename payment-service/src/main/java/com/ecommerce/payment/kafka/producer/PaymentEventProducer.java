package com.ecommerce.payment.kafka.producer;
import com.ecommerce.payment.model.Payment;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

    @Service
    public class PaymentEventProducer {

        @Autowired
        private KafkaTemplate<String,PaymentProcessedEvent> kafkaTemplate;
        public void sendPaymentEvent(Payment payment){
            PaymentProcessedEvent event = new PaymentProcessedEvent(
                    payment.getOrderId(),
                    payment.getTransactionId(),
                    payment.getPaymentMethod(),
                    payment.getStatus()
            );

            kafkaTemplate.send("payment-processed", event);
        }
    }