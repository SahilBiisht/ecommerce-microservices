package com.ecommerce.product_service.repository;

import com.ecommerce.product_service.entitiy.Product;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends MongoRepository<Product, String> {
    List<Product> findByActiveTrue();
    List<Product> findByCategoryAndActiveTrue(String category);
    List<Product> findByPriceBetweenAndActiveTrue(double min, double max);
    List<Product> findByQuantityGreaterThanAndActiveTrue(int quantity);
    List<Product> findByNameContainingIgnoreCaseOrDescriptionContainingIgnoreCase(String name, String description);
}
