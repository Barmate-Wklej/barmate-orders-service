package com.p1h.barmateordersservice.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder(toBuilder = true)
@Document("Tips")
public class TipEntity {
    @Id
    private String id;
    private String orderId;
    private String username;
    private Integer amount;
}
