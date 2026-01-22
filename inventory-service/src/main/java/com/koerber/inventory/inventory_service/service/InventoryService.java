package com.koerber.inventory.inventory_service.service;

import com.koerber.inventory.inventory_service.entity.InventoryBatch;
import com.koerber.inventory.inventory_service.repository.InventoryRepository;
import com.koerber.inventory.inventory_service.service.factory.InventoryHandler;
import com.koerber.inventory.inventory_service.service.factory.InventoryHandlerFactory;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class InventoryService {
    private final InventoryRepository repository;
    private final InventoryHandlerFactory factory;

    public List<InventoryBatch> getInventory(Long productId){
        return  repository.findByProductIdOrderByExpiryDateAsc(productId);
    }

    public List<InventoryBatch> reserveInventory(Long productId, int quantity){
        InventoryHandler handler = factory.getHandler("EXPIRY");
        return  handler.reserveStock(productId, quantity);
    }
}
