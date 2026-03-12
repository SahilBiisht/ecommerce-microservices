package com.ecommerce.product_service.service;

import com.ecommerce.product_service.entitiy.Product;

import java.util.List;

public interface ProductService {

    Product  createProduct(Product product);
    Product  getProductById(String id);

    List<Product> getAllProduct();

    Product updateProduct(String id ,Product product );

    void deleteProduct(String id);

    List<Product> getActiveProducts();
    List<Product> getProductsByCategory(String category);
    List<Product> getProductsByPriceRange(double min, double max);
    List<Product> getProductsInStock();
    List<Product> searchProducts(String keyword);
    List<Product> getRecentlyAddedProducts(int limit);
    void updateStock(String productId, int quantitySold);
    List<Product> getProductsForPromotion();
}
