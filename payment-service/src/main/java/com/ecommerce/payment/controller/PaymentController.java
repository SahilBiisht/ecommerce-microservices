package com.ecommerce.payment.controller;

import com.ecommerce.payment.dto.PaymentResponseDto;
import com.ecommerce.payment.model.Payment;
import com.ecommerce.payment.service.PaymentService;
import lombok.Getter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.http.ResponseEntity;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;


@RestController
@RequestMapping("/payment")
public class PaymentController {
    @Autowired
    private PaymentService paymentService;

    @Autowired
    private ModelMapper modelMapper;

    @GetMapping("/get/{orderId}")
    public ResponseEntity<PaymentResponseDto> getPayment(@PathVariable String orderId)
    {
        Payment payment = paymentService.getPayment(orderId);
        PaymentResponseDto response = modelMapper.map(payment , PaymentResponseDto.class);
        return new ResponseEntity<>(response , HttpStatus.FOUND);
    }
    @PostMapping("/process/{orderId}")
    public ResponseEntity<PaymentResponseDto>  processPayment(@PathVariable String orderId){
        Payment payment = paymentService.processPayment(orderId);
        PaymentResponseDto response =modelMapper.map(payment,PaymentResponseDto.class);
        return new ResponseEntity<>(response , HttpStatus.FOUND);
    }

}
