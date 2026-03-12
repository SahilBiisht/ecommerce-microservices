package com.ecommerce.payment.kafka.cosumer;

import com.ecommerce.payment.enums.PaymentStatus;
import com.ecommerce.payment.model.Payment;
import com.ecommerce.payment.service.PaymentService;
import jakarta.ws.rs.Consumes;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class OrderEventConsumer {
    @Autowired
    private  PaymentService paymentService;

    @KafkaListener(topics = "order-created", groupId = "payment-group")
    public void consume(OrderEventCreated event) {

                Payment payment = new Payment();
                payment.setOrderId(event.getOrderId());
                payment.setProductId(event.getProductId());
                payment.setQuantity(event.getQuantity());
                payment.setStatus(PaymentStatus.PENDING);
        paymentService.createPendingPayment(payment);
    }

}
