package com.koerber.order.order_service.client;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Map;

@Component
@RequiredArgsConstructor
public class InventoryClient {

    private final RestTemplate restTemplate;

    @Value("${inventory.service.base-url}")
    private String inventoryBaseUrl;

    @SuppressWarnings("unchecked")
    public List<Long> reserveInventory(Long productId, int quantity){

        Map<String, Object> request = Map.of(
                "productId", productId,
                "quantity", quantity
        );

        return restTemplate.postForObject(
                inventoryBaseUrl + "/inventory/update",
                request,
                List.class
        );
    }
}
