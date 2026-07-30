package com.ecommerce.product_service.cache;

import com.ecommerce.product_service.entitiy.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ProductCacheServiceImpl  implements ProductCacheService{
    private static final String KEY = "PRODUCT";
    @Autowired
    private RedisTemplate<String, Product> redisTemplate;
    @Override
    public void save(Product product) {
        redisTemplate.opsForHash().put(KEY , product.getId() ,product);
        redisTemplate.expire(KEY, Duration.ofMinutes(30));
    }

    @Override
    public Optional<Product> get(String productId) {
        return Optional.ofNullable((Product) redisTemplate.opsForHash().get(KEY , productId));
    }

    @Override
    public void delete(String productId) {
        redisTemplate.opsForHash().delete(KEY , productId);
    }

    @Override
    public List<Product> getAll() {
        return redisTemplate.opsForHash().values(KEY).stream().map(p -> (Product) p).collect(Collectors.toList());
    }

    @Override
    public List<Product> getByCategory(String category) {
        return getAll().stream().filter(p -> p.getCategory()!=null && p.getCategory().equalsIgnoreCase(category)).collect(Collectors.toList());
    }

    @Override
    public List<Product> getActiveProducts() {
        return getAll().stream().filter(Product :: isActive).collect(Collectors.toList());
    }

    @Override
    public List<Product> getPromotionalProducts() {
        LocalDateTime now = LocalDateTime.now();
        return getAll().stream().
                filter(p -> p.getDiscount() !=null && p.getDiscount() >0).
                filter(p-> p.getPromoStart() == null || !p.getPromoStart().isAfter(now)).
                filter(p-> p.getPromoEnd() ==null || ! p.getPromoEnd().isBefore(now)).
                collect(Collectors.toList());
    }

    @Override
    public void clearAll() {
        redisTemplate.delete(KEY);
    }
}
