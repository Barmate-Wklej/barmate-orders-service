package com.p1h.barmateordersservice.controller;

import com.p1h.barmateordersservice.model.OrderCreatedDto;
import com.p1h.barmateordersservice.model.OrderStatus;
import com.p1h.barmateordersservice.model.OrderUserDto;
import com.p1h.barmateordersservice.service.OrdersService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/orders")
public class OrdersController {
    private final OrdersService ordersService;

    @GetMapping("{seatId}")
    public ResponseEntity<List<OrderUserDto>> getOrders(@PathVariable Integer seatId) {
        var orders = ordersService.getOrders(seatId);
        return ResponseEntity.ok(orders);
    }

    @GetMapping("/created")
    public ResponseEntity<List<OrderCreatedDto>> getOrdersCreated() {
        var orders = ordersService.getOrdersCreated(OrderStatus.CREATED);
        return ResponseEntity.ok(orders);
    }

    @GetMapping("/ready")
    public ResponseEntity<List<OrderCreatedDto>> getOrdersReady() {
        var orders = ordersService.getOrdersCreated(OrderStatus.READY);
        return ResponseEntity.ok(orders);
    }
}