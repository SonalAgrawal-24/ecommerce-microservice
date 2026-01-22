package com.koerber.order.order_service.service;

import com.koerber.order.order_service.client.InventoryClient;
import com.koerber.order.order_service.dto.OrderRequest;
import com.koerber.order.order_service.dto.OrderResponse;
import com.koerber.order.order_service.entity.Order;
import com.koerber.order.order_service.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.cglib.core.Local;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository repository;
    private final InventoryClient inventoryClient;

    @Transactional
    public OrderResponse placeOrder(OrderRequest request){

        List<Long> batchIds = inventoryClient.
                reserveInventory(
                        request.getProductId(),
                        request.getQuantity()
                );

        Order order = new Order();
        order.setProductId(request.getProductId());
        order.setQuantity(request.getQuantity());
        order.setStatus("PLACED");
        order.setOrderDate(LocalDate.now());

        repository.save(order);

        return OrderResponse.builder()
                .orderId((order.getOrderId()))
                .productId(order.getProductId())
                .quantity(order.getQuantity())
                .status(order.getStatus())
                .reservedFromBatchIds(batchIds)
                .message("Order placed. Inventory reserved.")
                .build();
    }
}
