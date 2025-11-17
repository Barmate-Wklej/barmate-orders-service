package com.p1h.barmateordersservice.model;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class OrderUserDto {
    private String orderId;
    private Integer seatId;
    private OrderStatus orderStatus;
    private List<String> items;
    private boolean tipped;
}
