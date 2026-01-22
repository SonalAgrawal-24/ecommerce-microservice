package com.koerber.inventory.inventory_service.controller;

import com.koerber.inventory.inventory_service.dto.InventoryRequest;
import com.koerber.inventory.inventory_service.dto.InventoryResponse;
import com.koerber.inventory.inventory_service.service.InventoryService;
import com.koerber.inventory.inventory_service.dto.InventoryRequest;
import com.koerber.inventory.inventory_service.dto.InventoryResponse;
import com.koerber.inventory.inventory_service.service.InventoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/inventory")
@RequiredArgsConstructor
public class InventoryController {

    private final InventoryService service;

    @GetMapping("/{productId}")
    public InventoryResponse getInventory(@PathVariable Long productId){
        return InventoryResponse.from(service.getInventory(productId));
    }

    @PostMapping("/update")
    public List<Long> updateInventpry(@RequestBody InventoryRequest request){
        return service.reserveInventory(
                request.getProductId(),
                request.getQuantity()
        ).stream().map(b-> b.getBatchId()).toList();
    }
}
