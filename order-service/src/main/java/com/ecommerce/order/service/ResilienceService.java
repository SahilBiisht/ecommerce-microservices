package com.ecommerce.order.service;

public interface ResilienceService {
    boolean checkStockAvailabilityWithResilience(String productId, int quantity);

}
