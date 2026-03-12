package com.ecommerce.order.service.serviceimpl;

import com.ecommerce.order.exception.OutOfStockException;
import com.ecommerce.order.feignclient.InventoryClient;
import com.ecommerce.order.service.ResilienceService;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.stereotype.Service;

@Service
public class ResilienceServiceImpl implements ResilienceService {

    private final InventoryClient inventoryClient;

    public ResilienceServiceImpl(InventoryClient inventoryClient) {
        this.inventoryClient = inventoryClient;
    }

    @Override
    @CircuitBreaker(name = "inventoryService" , fallbackMethod = "fallBackCheckStock")
    public boolean checkStockAvailabilityWithResilience(String productId, int quantity) {
        return inventoryClient.checkStock(productId,quantity);
    }
    public boolean fallBackCheckStock(String productId, Integer quantity, Throwable t)
    {
        throw  new OutOfStockException("Unable to check stock for product: " + productId + ", due to: " + t.getMessage());
    }
}
