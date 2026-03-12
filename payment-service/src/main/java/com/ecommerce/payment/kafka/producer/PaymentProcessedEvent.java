package com.ecommerce.payment.kafka.producer;

import com.ecommerce.payment.enums.PaymentMethod;
import com.ecommerce.payment.enums.PaymentStatus;


public class PaymentProcessedEvent {
    private String orderId;
    private String transactionId;
    private PaymentMethod paymentMethod;
    private PaymentStatus status;

    public PaymentProcessedEvent() {
    }

    public PaymentProcessedEvent(String orderId, String transactionId,
                                 PaymentMethod paymentMethod,
                                 PaymentStatus status) {
        this.orderId = orderId;
        this.transactionId = transactionId;
        this.paymentMethod = paymentMethod;
        this.status = status;
    }

    public String getOrderId() {
        return orderId;
    }

    public String getTransactionId() {
        return transactionId;
    }

    public PaymentMethod getPaymentMethod() {
        return paymentMethod;
    }

    public PaymentStatus getStatus() {
        return status;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public void setTransactionId(String transactionId) {
        this.transactionId = transactionId;
    }

    public void setPaymentMethod(PaymentMethod paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public void setStatus(PaymentStatus status) {
        this.status = status;
    }
}