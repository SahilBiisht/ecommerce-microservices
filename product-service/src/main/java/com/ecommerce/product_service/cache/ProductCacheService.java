package com.ecommerce.product_service.cache;

import com.ecommerce.product_service.entitiy.Product;

import java.util.List;
import java.util.Optional;

public interface ProductCacheService {
    // Basic CRUD
    void save(Product product);
    Optional<Product> get(String productId);
    void delete(String productId);
    List<Product> getAll();

    // Advanced
    List<Product> getByCategory(String category);
    List<Product> getActiveProducts();
    List<Product> getPromotionalProducts();
    void clearAll();
}
