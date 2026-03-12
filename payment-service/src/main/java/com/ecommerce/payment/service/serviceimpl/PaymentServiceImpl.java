package com.ecommerce.payment.service.serviceimpl;

import com.ecommerce.payment.enums.PaymentMethod;
import com.ecommerce.payment.enums.PaymentStatus;

import java.util.Random;
import java.util.UUID;
import com.ecommerce.payment.kafka.producer.PaymentEventProducer;
import com.ecommerce.payment.model.Payment;
import com.ecommerce.payment.repository.PaymentRepository;
import com.ecommerce.payment.service.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PaymentServiceImpl implements PaymentService {
    @Autowired
    private  PaymentRepository paymentRepository;

    @Autowired
    private  PaymentEventProducer producer;

    @Override
    public void createPendingPayment(Payment payment) {
        payment.setStatus(PaymentStatus.PENDING);
        paymentRepository.save(payment);
    }

    @Override
    public Payment processPayment(String orderId) {

        Payment payment = paymentRepository.findByOrderId(orderId);
        payment.setStatus(PaymentStatus.PROCESSING);

        boolean success = new Random().nextBoolean();

        payment.setTransactionId(UUID.randomUUID().toString());
        payment.setPaymentMethod(PaymentMethod.UPI);
        payment.setAmount(1033.00* payment.getQuantity());

        if(success)
            payment.setStatus(PaymentStatus.SUCCESS);
        else
            payment.setStatus(PaymentStatus.FAILED);
        if (payment.getIdempotencyKey() == null) {
            payment.setIdempotencyKey(UUID.randomUUID().toString());
        }
        producer.sendPaymentEvent(payment);
        return paymentRepository.save(payment);
    }

    @Override
    public Payment getPayment(String orderId) {
        Payment payment = paymentRepository.findByOrderId(orderId);
        return payment;
    }

}
