package com.ecommerce.order.service.serviceimpl;

import com.ecommerce.order.exception.OrderNotFound;
import com.ecommerce.order.exception.OutOfStockException;
import com.ecommerce.order.kafka.OrderEventCreated;
import com.ecommerce.order.kafka.OrderEventProducer;
import com.ecommerce.order.model.Order;
import com.ecommerce.order.model.OrderItem;
import com.ecommerce.order.repository.OrderRepository;
import com.ecommerce.order.service.OrderService;
import com.ecommerce.order.service.ResilienceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


@Service
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;
    private final ResilienceService resilienceService;
    private final OrderEventProducer orderEventProducer;

    @Autowired
    public OrderServiceImpl(OrderRepository orderRepository, ResilienceService resilienceService , OrderEventProducer orderEventProducer) {
        this.orderRepository = orderRepository;
        this.resilienceService = resilienceService;
        this.orderEventProducer=orderEventProducer;
    }

    // Create an order after checking stock availability
    @Override
    public Order createOrder(Order order) {
        // Check stock availability for each item in the order using Resilience Service
        for (OrderItem item : order.getItems()) {
            boolean isStockAvailable = resilienceService.checkStockAvailabilityWithResilience(item.getProductId(), item.getQuantity());
            if (!isStockAvailable) {
                throw new OutOfStockException("Stock not available for product: " + item.getProductId());
            }
        }
        // If stock is available, save the order to the database
        Order savedorder = orderRepository.save(order);
        savedorder.getItems().forEach(item ->{
            OrderEventCreated event = new OrderEventCreated();

            event.setOrderId(savedorder.getId());
            event.setProductId(item.getProductId());
            event.setQuantity(item.getQuantity());

            orderEventProducer.sendOrderCreatedEvent(event);

        });
        return savedorder;
    }

    // Update order status based on payment status
    @Override
    public void updateOrderStatus(String orderId, String paymentStatus) {
        // Retrieve the order from the database
        Order order = orderRepository.findById(orderId).orElseThrow(() -> new RuntimeException("Order not found: " + orderId));

        // Update the order status based on the payment status
        if ("COMPLETED".equals(paymentStatus)) {
            order.setStatus("PAYMENT_COMPLETED");
        } else if ("FAILED".equals(paymentStatus)) {
            order.setStatus("PAYMENT_FAILED");
        }

        // Save the updated order back to the database
        orderRepository.save(order);
    }

    @Override
    public boolean checkStockAvailability(String productId, int quantity) {
        return resilienceService.checkStockAvailabilityWithResilience(productId, quantity);
    }

    @Override
    public Order getOrder(String id) {
         Order order = orderRepository.findById(id).orElseThrow(()->new OrderNotFound(" order with id " + id  + "  is not  present "));
         return order;
    }
}