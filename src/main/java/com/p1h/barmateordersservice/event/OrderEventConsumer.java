package com.p1h.barmateordersservice.event;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.p1h.barmateordersservice.model.OrderCreatedDto;
import com.p1h.barmateordersservice.model.OrderDeliveredDto;
import com.p1h.barmateordersservice.model.OrderReadyDto;
import com.p1h.barmateordersservice.model.OrderStatus;
import com.p1h.barmateordersservice.service.OrdersService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@RequiredArgsConstructor
public class OrderEventConsumer {
    private final ObjectMapper objectMapper;
    private final OrdersService ordersService;

    @KafkaListener(topics = "orders.created", groupId = "orders-group")
    public void consumeCreated(String orderCreatedEvent) {
        try {
            log.info("Consumed CREATED: " + orderCreatedEvent);
            var order = objectMapper.readValue(orderCreatedEvent, OrderCreatedDto.class);
            ordersService.saveOrder(order);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
    }

    @KafkaListener(topics = "orders.ready", groupId = "orders-group")
    public void consumeReady(String orderReadyEvent) {
        try {
            log.info("Consumed READY: " + orderReadyEvent);
            var order = objectMapper.readValue(orderReadyEvent, OrderReadyDto.class);
            ordersService.updateOrder(order, OrderStatus.READY);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
    }

    @KafkaListener(topics = "orders.delivered", groupId = "orders-group")
    public void consumeDelivered(String orderDeliveredEvent) {
        try {
            log.info("Consumed DELIVERED: " + orderDeliveredEvent);
            var order = objectMapper.readValue(orderDeliveredEvent, OrderDeliveredDto.class);
            ordersService.updateOrder(order, OrderStatus.DELIVERED);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
    }
}
