package com.ecommerce.notification.kafka.consumer;

public class StockLowEvent {
    private String productId;
    private Integer remaining;

    public String getProductId() {
        return productId;
    }

    public void setProductId(String productId) {
        this.productId = productId;
    }

    public Integer getRemaining() {
        return remaining;
    }

    public void setRemaining(Integer remaining) {
        this.remaining = remaining;
    }
}
