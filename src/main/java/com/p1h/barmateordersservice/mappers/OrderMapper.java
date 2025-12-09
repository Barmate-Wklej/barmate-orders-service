package com.p1h.barmateordersservice.mappers;

import com.p1h.barmate.*;
import com.p1h.barmateordersservice.model.*;

public class OrderMapper {
    public static OrderView avroOrderToOrderView(Order order) {
        return new OrderView(order.getOrderId(),
                order.getSeatId(),
                order.getUsername(),
                order.getItems(),
                order.getOrderStatus(),
                order.getTipped(),
                order.getCreatedAt());
    }

    public static OrderView avroOrderReadyToOrderView(OrderReady order) {
        return new OrderView(order.getOrderId(),
                order.getSeatId(),
                null,
                null,
                "READY",
                null,
                null);
    }

    public static OrderView avroOrderDeliveredToOrderView(OrderDelivered order) {
        return new OrderView(order.getOrderId(),
                order.getSeatId(),
                null,
                null,
                "DELIVERED",
                null,
                null);
    }

    public static OrderView avroOrderCancelToOrderView(OrderCancel order) {
        return new OrderView(order.getOrderId(),
                order.getSeatId(),
                null,
                null,
                "CANCELED",
                null,
                null);
    }

    public static OrderView avroTipToOrderView(Tip tip) {
        return new OrderView(
                tip.getOrderId(),
                null,
                tip.getUsername(),
                null,
                null,
                true,
                null);
    }

    public static OrderUserDto orderViewToOrderUserDto(OrderView orderView) {
        return OrderUserDto.builder()
                .orderId(orderView.getOrderId())
                .seatId(orderView.getSeatId())
                .orderStatus(OrderStatus.valueOf(orderView.getOrderStatus()))
                .items(orderView.getItems())
                .tipped(orderView.getTipped())
                .build();
    }

    public static OrderCreatedDto orderViewToOrderCreatedDto(OrderView orderView) {
        return OrderCreatedDto.builder()
                .orderId(orderView.getOrderId())
                .seatId(orderView.getSeatId())
                .orderStatus(OrderStatus.valueOf(orderView.getOrderStatus()))
                .userName(orderView.getUsername())
                .items(orderView.getItems())
                .createdAt(orderView.getCreatedAt())
                .build();
    }

    public static OrderReadyDto orderViewToOrderReadyDto(OrderView orderView) {
        return OrderReadyDto.builder()
                .orderId(orderView.getOrderId())
                .seatId(orderView.getSeatId())
                .orderStatus(OrderStatus.valueOf(orderView.getOrderStatus()))
                .build();
    }

    public static OrderDeliveredDto orderViewToOrderDeliveredDto(OrderView orderView) {
        return OrderDeliveredDto.builder()
                .orderId(orderView.getOrderId())
                .seatId(orderView.getSeatId())
                .orderStatus(OrderStatus.valueOf(orderView.getOrderStatus()))
                .build();
    }

    public static OrderCancelDto orderViewToOrderCancelDto(OrderView orderView) {
        return OrderCancelDto.builder()
                .orderId(orderView.getOrderId())
                .seatId(orderView.getSeatId())
                .orderStatus(OrderStatus.valueOf(orderView.getOrderStatus()))
                .build();
    }
}
