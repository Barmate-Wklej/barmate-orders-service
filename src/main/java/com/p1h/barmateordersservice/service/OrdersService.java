package com.p1h.barmateordersservice.service;

import com.p1h.barmate.Order;
import com.p1h.barmateordersservice.mappers.OrderMapper;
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

    public void saveOrder(Order orderCreated) {
        var orderEntity = OrderMapper.orderCreatedAvroToOrderEntity(orderCreated);
        ordersRepository.save(orderEntity);
    }

    public void updateOrder(OrderDto orderDto) {
        ordersRepository.findByOrderId(orderDto.getOrderId())
                .map(orderEntity -> orderEntity.toBuilder()
                        .orderStatus(orderDto.getOrderStatus())
                        .build())
                .ifPresent(ordersRepository::save);
    }

    public void cancelOrder(OrderCancelDto orderDto) {
        ordersRepository.findByOrderId(orderDto.getOrderId())
                .map(orderEntity -> orderEntity.toBuilder()
                        .orderStatus(orderDto.getOrderStatus())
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
