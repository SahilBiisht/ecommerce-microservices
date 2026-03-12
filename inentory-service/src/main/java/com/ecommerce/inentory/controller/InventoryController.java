package com.ecommerce.inentory.controller;


import com.ecommerce.inentory.dto.InventoryRequest;
import com.ecommerce.inentory.dto.InventoryResponse;
import com.ecommerce.inentory.mapper.InventoryMapper;
import com.ecommerce.inentory.model.Inventory;
import com.ecommerce.inentory.service.InventoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/inventory")
public class InventoryController {

    @Autowired
    private InventoryService service;



    // --- Add stock ---
    @PostMapping("/add")
    public ResponseEntity<InventoryResponse> addStock(@RequestBody InventoryRequest request){
        Inventory inventory = service.addStock(request);
        InventoryResponse response = InventoryMapper.toResponse(inventory);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    // --- Check stock availability ---
    @GetMapping("/check")
    public ResponseEntity<Boolean> checkStock(@RequestParam String productId,
                                              @RequestParam Integer quantity){
        boolean available = service.checkStock(productId, quantity);
        return ResponseEntity.ok(available);
    }
}