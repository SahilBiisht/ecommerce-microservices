package com.ecommerce.order.controller;

import com.ecommerce.order.dto.OrderRequest;
import com.ecommerce.order.dto.OrderResponse;

import com.ecommerce.order.model.Order;
import com.ecommerce.order.service.OrderService;
import lombok.Getter;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderService orderService;

    // No need to @Autowired the OrderMapper
    private final ModelMapper modelMapper;

    public OrderController(OrderService orderService, ModelMapper modelMapper) {
        this.orderService = orderService;
        this.modelMapper = modelMapper;
    }

    // Create an Order
    @PostMapping("/create")
    public ResponseEntity<OrderResponse> createOrder(@RequestBody OrderRequest orderRequest) {
        // Convert OrderRequestDTO to Order Entity
        Order order = modelMapper.map(orderRequest , Order.class);
        order.setStatus("CREATED");
        order.setCreatedAt(LocalDateTime.now());

        // Call service layer to process the order (save it)
        Order savedOrder = orderService.createOrder(order);

        // Convert saved order back to OrderResponseDTO to return
        OrderResponse orderResponse = modelMapper.map(savedOrder ,OrderResponse.class);

        return new ResponseEntity<OrderResponse>(orderResponse, HttpStatus.CREATED);
    }
    @GetMapping("/get/{id}")
    public ResponseEntity<OrderResponse> getOrder(@PathVariable String id)
    {
        Order order = orderService.getOrder(id);
        OrderResponse response = modelMapper.map(order,OrderResponse.class);
        return new ResponseEntity<>(response,HttpStatus.FOUND);
    }
}
