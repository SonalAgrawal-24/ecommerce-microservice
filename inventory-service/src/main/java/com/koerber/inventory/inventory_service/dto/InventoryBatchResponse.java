package com.koerber.inventory.inventory_service.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.cglib.core.Local;

import java.time.LocalDate;

@Data
@AllArgsConstructor
public class InventoryBatchResponse {
    private Long batchId;
    private Integer quantity;
    private LocalDate expiryDate;
}
