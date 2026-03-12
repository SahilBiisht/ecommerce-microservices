package com.ecommerce.product_service.dto;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
public class ProductResponseDTO {
        private String id;                      // Product ID
        private String name;                    // Product name
        private String description;             // Product description
        private double price;                   // Base price
        private Double discount;                // Discount percentage
        private double finalPrice;              // Price after discount
        private List<String> images;            // URLs of images
        private String category;                // Category name
        private int quantity;                   // Stock quantity
        private boolean active;               // Active or not
        private LocalDateTime createdAt;        // Creation timestamp
        private LocalDateTime updatedAt;        // Last update timestamp
        private LocalDateTime promoStart;       // Optional promotion start
        private LocalDateTime promoEnd;         // Optional promotion end

        public String getId() {
                return id;
        }

        public void setId(String id) {
                this.id = id;
        }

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

        public double getFinalPrice() {
                return finalPrice;
        }

        public void setFinalPrice(double finalPrice) {
                this.finalPrice = finalPrice;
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

        public LocalDateTime getCreatedAt() {
                return createdAt;
        }

        public void setCreatedAt(LocalDateTime createdAt) {
                this.createdAt = createdAt;
        }

        public LocalDateTime getUpdatedAt() {
                return updatedAt;
        }

        public void setUpdatedAt(LocalDateTime updatedAt) {
                this.updatedAt = updatedAt;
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