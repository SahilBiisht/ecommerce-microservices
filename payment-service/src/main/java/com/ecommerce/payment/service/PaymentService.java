package com.ecommerce.payment.service;

import com.ecommerce.payment.model.Payment;

public interface PaymentService {
    void createPendingPayment(Payment payment);

    Payment processPayment(String orderId);
    Payment getPayment(String orderId);

}
