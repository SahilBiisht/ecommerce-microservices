package com.ecommerce.payment.model;


import com.ecommerce.payment.enums.PaymentMethod;
import com.ecommerce.payment.enums.PaymentStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import java.time.Instant;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Data;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.annotation.Version;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Document(collection = "payments")
public class Payment {

        @Id
        private String id;

        private String orderId;

        private String productId;

        private Integer quantity;

        private Double amount;

        private String transactionId;

        private String idempotencyKey;

        private PaymentMethod paymentMethod;

        private PaymentStatus status;

        public Payment() {
        }

        @Version
        private Long version;

        @CreatedDate
        private Instant createdAt;

        @LastModifiedDate
        private Instant updatedAt;

        public String getId() {
                return id;
        }

        public void setId(String id) {
                this.id = id;
        }

        public String getOrderId() {
                return orderId;
        }

        public void setOrderId(String orderId) {
                this.orderId = orderId;
        }

        public String getProductId() {
                return productId;
        }

        public void setProductId(String productId) {
                this.productId = productId;
        }

        public Integer getQuantity() {
                return quantity;
        }

        public void setQuantity(Integer quantity) {
                this.quantity = quantity;
        }

        public Double getAmount() {
                return amount;
        }

        public void setAmount(Double amount) {
                this.amount = amount;
        }

        public String getTransactionId() {
                return transactionId;
        }

        public void setTransactionId(String transactionId) {
                this.transactionId = transactionId;
        }

        public String getIdempotencyKey() {
                return idempotencyKey;
        }

        public void setIdempotencyKey(String idempotencyKey) {
                this.idempotencyKey = idempotencyKey;
        }

        public PaymentMethod getPaymentMethod() {
                return paymentMethod;
        }

        public void setPaymentMethod(PaymentMethod paymentMethod) {
                this.paymentMethod = paymentMethod;
        }

        public PaymentStatus getStatus() {
                return status;
        }

        public void setStatus(PaymentStatus status) {
                this.status = status;
        }

        public Long getVersion() {
                return version;
        }

        public void setVersion(Long version) {
                this.version = version;
        }

        public Instant getCreatedAt() {
                return createdAt;
        }

        public void setCreatedAt(Instant createdAt) {
                this.createdAt = createdAt;
        }

        public Instant getUpdatedAt() {
                return updatedAt;
        }

        public void setUpdatedAt(Instant updatedAt) {
                this.updatedAt = updatedAt;
        }
}

