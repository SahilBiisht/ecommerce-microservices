package com.ecommerce.order.service;

import com.ecommerce.order.model.Order;

    public interface OrderService {

        // Create an order
        Order createOrder(Order order);
        Order getOrder(String id);

        // Update order status based on payment status
        void updateOrderStatus(String orderId, String paymentStatus);

        // Check stock availability before creating the order
        boolean checkStockAvailability(String productId, int quantity);
    }
