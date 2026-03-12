package com.ecommerce.order.dto;

import com.ecommerce.order.model.OrderItem;

import java.util.List;

public class OrderRequest {
    private String userId;  // Changed to String
    private List<OrderItem> items;
    private Double totalAmount;

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public List<OrderItem> getItems() {
        return items;
    }

    public void setItems(List<OrderItem> items) {
        this.items = items;
    }

    public Double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(Double totalAmount) {
        this.totalAmount = totalAmount;
    }
}
