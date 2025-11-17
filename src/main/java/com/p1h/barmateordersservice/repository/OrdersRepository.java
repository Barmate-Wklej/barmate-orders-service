package com.p1h.barmateordersservice.repository;

import com.p1h.barmateordersservice.entity.OrderEntity;
import com.p1h.barmateordersservice.model.OrderStatus;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;
import java.util.Optional;

public interface OrdersRepository extends MongoRepository<OrderEntity, String> {
    Optional<OrderEntity> findByOrderId(String orderId);
    List<OrderEntity> findBySeatIdAndTippedIsFalse(Integer seatId);
    List<OrderEntity> findByOrderStatus(OrderStatus orderStatus);
}
