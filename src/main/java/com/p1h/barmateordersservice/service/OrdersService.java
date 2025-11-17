package com.p1h.barmateordersservice.service;

import com.p1h.barmateordersservice.entity.OrderEntity;
import com.p1h.barmateordersservice.model.*;
import com.p1h.barmateordersservice.repository.OrdersRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class OrdersService {
    private final OrdersRepository ordersRepository;

    public void saveOrder(OrderCreatedDto orderDto) {
        var orderEntity = OrderEntity.builder()
                .orderId(orderDto.getOrderId())
                .seatId(orderDto.getSeatId())
                .userName(orderDto.getUserName())
                .items(orderDto.getItems())
                .orderStatus(orderDto.getOrderStatus())
                .createdAt(orderDto.getCreatedAt())
                .build();
        ordersRepository.save(orderEntity);
    }

    public void updateOrder(OrderDto orderDto, OrderStatus status) {
        ordersRepository.findByOrderId(orderDto.getOrderId())
                .map(orderEntity -> orderEntity.toBuilder()
                        .orderStatus(status)
                        .build())
                .ifPresent(ordersRepository::save);
    }

    public List<OrderUserDto> getOrders(Integer seatId) {
        return ordersRepository
                .findBySeatIdAndTippedIsFalse(seatId).stream()
                .map(orderEntity -> OrderUserDto.builder()
                        .orderId(orderEntity.getOrderId())
                        .seatId(orderEntity.getSeatId())
                        .items(orderEntity.getItems())
                        .orderStatus(orderEntity.getOrderStatus())
                        .tipped(orderEntity.isTipped())
                        .build())
                .collect(Collectors.toList());
    }

    public List<OrderCreatedDto> getOrdersCreated(OrderStatus orderStatus) {
        return ordersRepository
                .findByOrderStatus(orderStatus).stream()
                .map(orderEntity -> OrderCreatedDto.builder()
                        .orderId(orderEntity.getOrderId())
                        .seatId(orderEntity.getSeatId())
                        .items(orderEntity.getItems())
                        .orderStatus(orderEntity.getOrderStatus())
                        .createdAt(orderEntity.getCreatedAt())
                        .build())
                .collect(Collectors.toList());
    }

    public void switchTipped(String orderId) {
        ordersRepository.findByOrderId(orderId)
                .map(orderEntity -> orderEntity.toBuilder()
                        .tipped(!orderEntity.isTipped())
                        .build())
                .ifPresent(ordersRepository::save);
    }
}
