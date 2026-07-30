package com.ecommerce.product_service.service;

import com.ecommerce.product_service.cache.ProductCacheService;
import com.ecommerce.product_service.entitiy.Product;
import com.ecommerce.product_service.exception.ProductNotFoundException;
import com.ecommerce.product_service.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProductServiceImpl implements ProductService{
    @Autowired
    private ProductRepository repository;
    @Autowired
    private ProductCacheService cache;
    @Override
    public Product createProduct(Product product) {
        product.setCreatedAt(LocalDateTime.now());
        product.setUpdatedAt(LocalDateTime.now());
        Product savedProduct = repository.save(product);
        cache.save(savedProduct);
        return savedProduct;
    }

    @Override
    public Product getProductById(String id) {
        return cache.get(id).orElseGet(()->{
            Product product = repository.findById(id).orElseThrow(()->new ProductNotFoundException("Product Not Found"));
            cache.save(product);
            return product;
        });
    }
    @Override
    public List<Product> getAllProduct() {
        List<Product> cached = cache.getAll();
        if(!cached .isEmpty()) return cached;
        List<Product> products = repository.findAll();
        products.forEach(cache :: save);
        return products;
    }

    @Override
    public Product updateProduct(String id, Product product) {
      Product existingProduct = repository.findById(id) .orElseThrow(()->  new ProductNotFoundException(" Product not present"));

        existingProduct.setName(product.getName());
        existingProduct.setDescription(product.getDescription());
        existingProduct.setPrice(product.getPrice());
        existingProduct.setDiscount(product.getDiscount());
        existingProduct.setImages(product.getImages());
        existingProduct.setCategory(product.getCategory());
        existingProduct.setQuantity(product.getQuantity());
        existingProduct.setActive(product.isActive());
        existingProduct.setPromoStart(product.getPromoStart());
        existingProduct.setPromoEnd(product.getPromoEnd());
        existingProduct.setUpdatedAt(LocalDateTime.now());

        Product savedProduct = repository.save(existingProduct);
        cache.save(savedProduct);
        return savedProduct;

    }

    @Override
    public void deleteProduct(String id) {
        repository.deleteById(id);
        cache.delete(id);
    }

    @Override
    public List<Product> getActiveProducts() {
        return cache.getActiveProducts();
    }

    @Override
    public List<Product> getProductsByCategory(String category) {
        return cache.getByCategory(category);
    }

    @Override
    public List<Product> getProductsByPriceRange(double min, double max) {
        return getAllProduct().stream().filter(p -> p.getPrice() >= min && p.getPrice() <=max).collect(Collectors.toList());
    }

    @Override
    public List<Product> getProductsInStock() {
        return getAllProduct().stream().filter(p -> p.getQuantity() >0).collect(Collectors.toList());
    }

    @Override
    public List<Product> searchProducts(String keyword) {
        String key = keyword.toLowerCase();
        return getAllProduct().stream().filter(p-> p.getName().toLowerCase().contains(key) ||
                p.getDescription().toLowerCase().contains(key) || p.getCategory().toLowerCase().contains(key)).collect(Collectors.toList());
    }

    @Override
    public List<Product> getRecentlyAddedProducts(int limit) {
        return getAllProduct().stream().sorted(Comparator.comparing(Product :: getCreatedAt).reversed()).limit(limit).collect(Collectors.toList());
    }

    @Override
    public void updateStock(String productId, int quantitySold) {
        Product product = repository.findById(productId).orElseThrow(()->new ProductNotFoundException("Product not found"));
        int newQuantity = product.getQuantity() - quantitySold;
        product.setQuantity(Math.max(newQuantity,0));
        product.setUpdatedAt(LocalDateTime.now());
        Product saved = repository.save(product);
        cache.save(saved);
    }

    @Override
    public List<Product> getProductsForPromotion() {
        return cache.getPromotionalProducts();
    }
}
