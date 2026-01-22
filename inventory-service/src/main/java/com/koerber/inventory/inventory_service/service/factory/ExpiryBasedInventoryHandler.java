package com.koerber.inventory.inventory_service.service.factory;

import com.koerber.inventory.inventory_service.InventoryServiceApplication;
import com.koerber.inventory.inventory_service.entity.InventoryBatch;
import com.koerber.inventory.inventory_service.repository.InventoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Component("EXPIRY_BASED")
@RequiredArgsConstructor
public class ExpiryBasedInventoryHandler {

    private final InventoryRepository repository;

    @Override
    @Transactional
    public  List<InventoryBatch> reserverStock(Long productId, int quantity) {
        List<InventoryBatch> batches = repository.findByProductIdOrderByExpiryDateAsc(productId, quantity);

        List<InventoryBatch> reserved = new ArrayList<>();

        for (InventoryBatch batch : batches) {
            if (quantity <= 0) break;

            int used = Math.min(batch.getQuantity(), quantity);
            batch.setQuantity(batch.getQuantity() - used);
            quantity -= used;

            reserved.add(batch);
        }

        if (quantity > 0) {
            throw new IllegalStateException("Insufficient inventory");
        }

        return reserved;
    }
}
