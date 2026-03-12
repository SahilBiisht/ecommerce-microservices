package com.ecommerce.order.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(OutOfStockException.class)
    public ResponseEntity<String> handleOutOfStockexception(OutOfStockException ex)
    {
        return new ResponseEntity<>(ex.getMessage() , HttpStatus.BAD_REQUEST);
    }
    @ExceptionHandler(OrderNotFound.class)
    public ResponseEntity<String> handleOrderNotFoundException(OrderNotFound ex)
    {
        return new ResponseEntity<>(ex.getMessage() ,HttpStatus.NOT_FOUND);
    }
    @ExceptionHandler(Exception.class)
    public ResponseEntity<String> handleException(Exception ex)
    {
        return new ResponseEntity<>(" An unexpected error occured  " + ex.getMessage() , HttpStatus.BAD_REQUEST);
    }
}
