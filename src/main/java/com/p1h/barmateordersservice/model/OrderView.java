package com.p1h.barmateordersservice.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrderView {
    private String orderId;
    private Integer seatId;
    private String username;
    private List<String> items;
    private String orderStatus;
    private Boolean tipped;
    private String createdAt;
}
