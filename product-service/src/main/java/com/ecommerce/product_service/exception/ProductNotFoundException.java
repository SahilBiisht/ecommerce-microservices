package com.ecommerce.product_service.exception;

public class ProductNotFoundException extends RuntimeException{
    public String message;
    public ProductNotFoundException(String message)
    {
        this.message = message;
    }
}
