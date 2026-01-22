package com.koerber.inventory.inventory_service.dto;

import com.koerber.inventory.inventory_service.entity.InventoryBatch;
import lombok.Data;

import java.util.List;

public class InventoryResponse {
    private Long productId;
    private String productName;
    private List<InventoryBatchResponse> batches;

    public static InventoryResponse from (List<InventoryBatch> batches){

        InventoryResponse response = new InventoryResponse();

        if(!batches.isEmpty()){
            response.productId = batches.get(0).getProductId();
            response.productName = batches.get(0).getProductName();
        }

        response.batches = batches.stream()
                .map(b -> new InventoryBatchResponse(
                        b.getBatchId(),
                        b.getQuantity(),
                        b.getExpiryDate()))
                .toList();
        return response;
    }
}
