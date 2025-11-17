package com.p1h.barmateordersservice.entity;

import com.p1h.barmateordersservice.model.OrderStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder(toBuilder = true)
@Document("Orders")
public class OrderEntity {
    @Id
    private String id;
    private String orderId;
    private Integer seatId;
    private String userName;
    private List<String> items;
    private OrderStatus orderStatus;
    @Builder.Default
    private boolean tipped = false;
    private String createdAt;
}
