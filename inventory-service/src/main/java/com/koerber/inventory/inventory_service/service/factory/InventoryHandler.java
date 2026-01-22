package com.koerber.inventory.inventory_service.service.factory;

import com.koerber.inventory.inventory_service.entity.InventoryBatch;

import java.util.List;

public interface InventoryHandler {

    List<InventoryBatch> reserveStock(Long productId, int quantity);
}
