package com.p1h.barmateordersservice.controller;

import com.p1h.barmateordersservice.mappers.OrderMapper;
import com.p1h.barmateordersservice.model.OrderCreatedDto;
import com.p1h.barmateordersservice.model.OrderReadyDto;
import com.p1h.barmateordersservice.model.OrderStatus;
import com.p1h.barmateordersservice.model.OrderUserDto;
import com.p1h.barmateordersservice.service.StreamStoreService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/orders/stream")
@RequiredArgsConstructor
public class OrdersQueryController {

    private final StreamStoreService storeService;

    @GetMapping("{seatId}")
    public ResponseEntity<List<OrderUserDto>> getOrdersBySeatId(@PathVariable Integer seatId) {
        var store = storeService.getOrdersStore();

        var orders = new ArrayList<OrderUserDto>();
        store.all().forEachRemaining(kv -> {
            var view = kv.value;
            if (view.getSeatId() != null && view.getSeatId().equals(seatId)) {
                orders.add(OrderMapper.orderViewToOrderUserDto(view));
            }
        });

        return ResponseEntity.ok(orders);
    }


    //TODO: Generify
    @GetMapping("/created")
    public ResponseEntity<List<OrderCreatedDto>> getOrdersCreated() {
        var store = storeService.getOrdersStore();

        var orders = new ArrayList<OrderCreatedDto>();
        store.all().forEachRemaining(kv -> {
            var view = kv.value;
            if (view.getOrderStatus() != null && view.getOrderStatus().equals(OrderStatus.CREATED.toString())) {
                orders.add(OrderMapper.orderViewToOrderCreatedDto(view));
            }
        });

        return ResponseEntity.ok(orders);
    }

    @GetMapping("/ready")
    public ResponseEntity<List<OrderReadyDto>> getOrdersReady() {
        var store = storeService.getOrdersStore();

        var orders = new ArrayList<OrderReadyDto>();
        store.all().forEachRemaining(kv -> {
            var view = kv.value;
            if (view.getOrderStatus() != null && view.getOrderStatus().equals(OrderStatus.READY.toString())) {
                orders.add(OrderMapper.orderViewToOrderReadyDto(view));
            }
        });

        return ResponseEntity.ok(orders);
    }

}
