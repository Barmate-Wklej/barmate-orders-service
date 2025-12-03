package com.p1h.barmateordersservice.event;

import com.p1h.barmate.Order;
import com.p1h.barmate.OrderCancel;
import com.p1h.barmate.OrderDelivered;
import com.p1h.barmate.OrderReady;
import com.p1h.barmateordersservice.mappers.OrderMapper;
import com.p1h.barmateordersservice.service.OrdersService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@RequiredArgsConstructor
public class OrderEventConsumer {
    private final OrdersService ordersService;

    @KafkaListener(topics = "orders.created", groupId = "orders-group")
    public void consumeCreatedAvro(Order orderCreated) {
        log.info("Consumed CREATED: " + orderCreated);
        ordersService.saveOrder(orderCreated);
    }

    @KafkaListener(topics = "orders.ready", groupId = "orders-group")
    public void consumeReady(OrderReady orderReady) {
        log.info("Consumed READY: " + orderReady);
        var orderReadyDto = OrderMapper.orderReadyAvroToOrderReadyDto(orderReady);
        ordersService.updateOrder(orderReadyDto);
    }

    @KafkaListener(topics = "orders.delivered", groupId = "orders-group")
    public void consumeDelivered(OrderDelivered orderDelivered) {
        log.info("Consumed DELIVERED: " + orderDelivered);
        var orderDeliveredDto = OrderMapper.orderDeliveredAvroToOrderDeliveredDto(orderDelivered);
        ordersService.updateOrder(orderDeliveredDto);
    }

    @KafkaListener(topics = "orders.cancel", groupId = "orders-group")
    public void consumeDelivered(OrderCancel orderCancel) {
        log.info("Consumed CANCEL: " + orderCancel);
        var orderCancelDto = OrderMapper.orderCancelAvroToOrderCancelDto(orderCancel);
        ordersService.cancelOrder(orderCancelDto);
    }
}
