package com.p1h.barmateordersservice.mappers;

import com.p1h.barmate.Order;
import com.p1h.barmateordersservice.entity.OrderEntity;
import com.p1h.barmateordersservice.model.OrderStatus;

public class OrderMapper {

    public static OrderEntity orderCreatedAvroToOrderEntity(Order orderCreated) {
        return OrderEntity.builder()
                .orderId(orderCreated.getOrderId())
                .seatId(orderCreated.getSeatId())
                .userName(orderCreated.getUsername())
                .items(orderCreated.getItems())
                .orderStatus(OrderStatus.valueOf(orderCreated.getOrderStatus()))
                .createdAt(orderCreated.getCreatedAt())
                .build();
    }

}
