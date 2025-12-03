package com.p1h.barmateordersservice.mappers;

import com.p1h.barmate.Order;
import com.p1h.barmate.OrderCancel;
import com.p1h.barmate.OrderDelivered;
import com.p1h.barmate.OrderReady;
import com.p1h.barmateordersservice.entity.OrderEntity;
import com.p1h.barmateordersservice.model.OrderCancelDto;
import com.p1h.barmateordersservice.model.OrderDeliveredDto;
import com.p1h.barmateordersservice.model.OrderReadyDto;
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

    public static OrderReadyDto orderReadyAvroToOrderReadyDto(OrderReady orderReady) {
        return OrderReadyDto.builder()
                .orderId(orderReady.getOrderId())
                .seatId(orderReady.getSeatId())
                .orderStatus(OrderStatus.valueOf(orderReady.getOrderStatus()))
                .build();
    }

    public static OrderDeliveredDto orderDeliveredAvroToOrderDeliveredDto(OrderDelivered orderDelivered) {
        return OrderDeliveredDto.builder()
                .orderId(orderDelivered.getOrderId())
                .seatId(orderDelivered.getSeatId())
                .orderStatus(OrderStatus.valueOf(orderDelivered.getOrderStatus()))
                .build();
    }

    public static OrderCancelDto orderCancelAvroToOrderCancelDto(OrderCancel orderCancel) {
        return OrderCancelDto.builder()
                .orderId(orderCancel.getOrderId())
                .seatId(orderCancel.getSeatId())
                .orderStatus(OrderStatus.CANCELED)
                .build();
    }
}
