package com.ecommerce.product_service.mapper;

import com.ecommerce.product_service.dto.ProductRequestDTO;
import com.ecommerce.product_service.dto.ProductResponseDTO;
import com.ecommerce.product_service.entitiy.Product;

public class ProductMapper {

    // --- Convert Request DTO to Entity ---
    public static Product toEntity(ProductRequestDTO dto) {
        if (dto == null) return null;
        Product product = new Product();
        product.setName(dto.getName());
        product.setDescription(dto.getDescription());
        product.setPrice(dto.getPrice());
        product.setDiscount(dto.getDiscount());
        product.setImages(dto.getImages());
        product.setCategory(dto.getCategory());
        product.setQuantity(dto.getQuantity());
        product.setActive(dto.isActive());
        product.setPromoStart(dto.getPromoStart());
        product.setPromoEnd(dto.getPromoEnd());
        return product;
    }

    // --- Convert Entity to Response DTO ---
    public static ProductResponseDTO toResponse(Product product) {
        if (product == null) return null;
        ProductResponseDTO dto = new ProductResponseDTO();
        dto.setId(product.getId());
        dto.setName(product.getName());
        dto.setDescription(product.getDescription());
        dto.setPrice(product.getPrice());
        dto.setDiscount(product.getDiscount());
        dto.setFinalPrice(calculateFinalPrice(product.getPrice(), product.getDiscount()));
        dto.setImages(product.getImages());
        dto.setCategory(product.getCategory());
        dto.setQuantity(product.getQuantity());
        dto.setActive(product.isActive());
        dto.setCreatedAt(product.getCreatedAt());
        dto.setUpdatedAt(product.getUpdatedAt());
        dto.setPromoStart(product.getPromoStart());
        dto.setPromoEnd(product.getPromoEnd());
        return dto;
    }

    // --- Optional: Calculate Final Price ---
    private static Double calculateFinalPrice(Double price, Double discount) {
        if (price == null) return null;
        if (discount == null || discount <= 0) return price;
        return price * (1 - discount / 100);
    }
}