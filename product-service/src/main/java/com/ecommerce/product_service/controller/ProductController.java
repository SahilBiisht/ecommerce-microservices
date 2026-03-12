package com.ecommerce.product_service.controller;

import com.ecommerce.product_service.dto.ProductRequestDTO;
import com.ecommerce.product_service.dto.ProductResponseDTO;
import com.ecommerce.product_service.entitiy.Product;
import com.ecommerce.product_service.mapper.ProductMapper;
import com.ecommerce.product_service.service.ProductService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/products")
public class ProductController {

    @Autowired
    private ProductService productService;

    // CREATE PRODUCT
    @PostMapping
    public ResponseEntity<ProductResponseDTO> createProduct(
            @RequestBody ProductRequestDTO requestDTO) {

        Product product = ProductMapper.toEntity(requestDTO);
        Product savedProduct = productService.createProduct(product);
        ProductResponseDTO response = ProductMapper.toResponse(savedProduct);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    // GET PRODUCT BY ID
    @GetMapping("/{id}")
    public ResponseEntity<ProductResponseDTO> getProductById(@PathVariable String id) {

        Product product = productService.getProductById(id);
        return ResponseEntity.ok(ProductMapper.toResponse(product));
    }

    // GET ALL PRODUCTS
    @GetMapping
    public ResponseEntity<List<ProductResponseDTO>> getAllProducts() {

        List<ProductResponseDTO> response = productService.getAllProduct()
                .stream()
                .map(ProductMapper::toResponse)
                .collect(Collectors.toList());

        return ResponseEntity.ok(response);
    }

    // UPDATE PRODUCT
    @PutMapping("/{id}")
    public ResponseEntity<ProductResponseDTO> updateProduct(
            @PathVariable String id,
            @RequestBody ProductRequestDTO requestDTO) {

        Product product = ProductMapper.toEntity(requestDTO);
        Product updatedProduct = productService.updateProduct(id, product);
        return ResponseEntity.ok(ProductMapper.toResponse(updatedProduct));
    }

    // DELETE PRODUCT
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable String id) {

        productService.deleteProduct(id);
        return ResponseEntity.noContent().build();
    }

    // GET ACTIVE PRODUCTS
    @GetMapping("/active")
    public ResponseEntity<List<ProductResponseDTO>> getActiveProducts() {

        List<ProductResponseDTO> response = productService.getActiveProducts()
                .stream()
                .map(ProductMapper::toResponse)
                .collect(Collectors.toList());

        return ResponseEntity.ok(response);
    }

    // GET PRODUCTS BY CATEGORY
    @GetMapping("/category/{category}")
    public ResponseEntity<List<ProductResponseDTO>> getProductsByCategory(
            @PathVariable String category) {

        List<ProductResponseDTO> response = productService.getProductsByCategory(category)
                .stream()
                .map(ProductMapper::toResponse)
                .collect(Collectors.toList());

        return ResponseEntity.ok(response);
    }

    // GET PRODUCTS BY PRICE RANGE
    @GetMapping("/price")
    public ResponseEntity<List<ProductResponseDTO>> getProductsByPriceRange(@RequestParam double min, @RequestParam double max) {

        List<ProductResponseDTO> response = productService.getProductsByPriceRange(min, max)
                .stream()
                .map(ProductMapper::toResponse)
                .collect(Collectors.toList());

        return ResponseEntity.ok(response);
    }

    // GET PRODUCTS IN STOCK
    @GetMapping("/stock")
    public ResponseEntity<List<ProductResponseDTO>> getProductsInStock() {

        List<ProductResponseDTO> response = productService.getProductsInStock()
                .stream()
                .map(ProductMapper::toResponse)
                .collect(Collectors.toList());

        return ResponseEntity.ok(response);
    }

    // SEARCH PRODUCTS
    @GetMapping("/search")
    public ResponseEntity<List<ProductResponseDTO>> searchProducts(
            @RequestParam String keyword) {

        List<ProductResponseDTO> response = productService.searchProducts(keyword)
                .stream()
                .map(ProductMapper::toResponse)
                .collect(Collectors.toList());

        return ResponseEntity.ok(response);
    }

    // RECENTLY ADDED PRODUCTS
    @GetMapping("/recent")
    public ResponseEntity<List<ProductResponseDTO>> getRecentlyAddedProducts(
            @RequestParam int limit) {

        List<ProductResponseDTO> response = productService.getRecentlyAddedProducts(limit)
                .stream()
                .map(ProductMapper::toResponse)
                .collect(Collectors.toList());

        return ResponseEntity.ok(response);
    }

    // UPDATE STOCK
    @PutMapping("/{id}/stock")
    public ResponseEntity<Void> updateStock(
            @PathVariable String id,
            @RequestParam int quantitySold) {

        productService.updateStock(id, quantitySold);
        return ResponseEntity.ok().build();
    }

    // GET PROMOTION PRODUCTS
    @GetMapping("/promotions")
    public ResponseEntity<List<ProductResponseDTO>> getProductsForPromotion() {

        List<ProductResponseDTO> response = productService.getProductsForPromotion()
                .stream()
                .map(ProductMapper::toResponse)
                .collect(Collectors.toList());

        return ResponseEntity.ok(response);
    }
}