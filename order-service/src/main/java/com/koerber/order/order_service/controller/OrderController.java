package com.koerber.order.order_service.controller;

import com.koerber.order.order_service.dto.OrderRequest;
import com.koerber.order.order_service.dto.OrderResponse;
import com.koerber.order.order_service.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/order")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService service;

    @PostMapping
    public OrderResponse placeOrder(@RequestBody OrderRequest request){
        return service.placeOrder(request);
    }
}
