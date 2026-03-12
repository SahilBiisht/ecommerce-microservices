package com.ecommerce.payment.exception;

import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
@RestControllerAdvice
public class GlobalExceptionHandler {
        @ExceptionHandler(PaymentException.class)
        public ResponseEntity<String> handlePaymentException(PaymentException ex){

            return new ResponseEntity<>(ex.getMessage() , HttpStatus.BAD_REQUEST);
        }
    }

