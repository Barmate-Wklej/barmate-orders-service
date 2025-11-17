package com.p1h.barmateordersservice.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

@Data
@NoArgsConstructor(force = true)
@AllArgsConstructor
@SuperBuilder
public abstract class OrderDto {
    private String orderId;
    private Integer seatId;
    private OrderStatus orderStatus;
}
