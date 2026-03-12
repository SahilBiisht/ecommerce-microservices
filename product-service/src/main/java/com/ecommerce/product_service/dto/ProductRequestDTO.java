package com.ecommerce.product_service.dto;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
public class ProductRequestDTO {

    private String name;                    // Product name
    private String description;             // Product description
    private double price;                   // Base price
    private Double discount;                // Discount percentage
    private List<String> images;            // URLs of product images
    private String category;                // Category name
    private int quantity;                   // Stock quantity
    private boolean active;               // Is product active
    private LocalDateTime promoStart;       // Optional promotion start date
    private LocalDateTime promoEnd;         // Optional promotion end date


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public Double getDiscount() {
        return discount;
    }

    public void setDiscount(Double discount) {
        this.discount = discount;
    }

    public List<String> getImages() {
        return images;
    }

    public void setImages(List<String> images) {
        this.images = images;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public LocalDateTime getPromoStart() {
        return promoStart;
    }

    public void setPromoStart(LocalDateTime promoStart) {
        this.promoStart = promoStart;
    }

    public LocalDateTime getPromoEnd() {
        return promoEnd;
    }

    public void setPromoEnd(LocalDateTime promoEnd) {
        this.promoEnd = promoEnd;
    }
}
