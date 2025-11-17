package com.p1h.barmateordersservice.model;

import lombok.*;
import lombok.experimental.SuperBuilder;

import java.util.List;

@Data
@NoArgsConstructor(force = true)
@EqualsAndHashCode(callSuper = true)
@SuperBuilder
public class OrderCreatedDto extends OrderDto {
    private String userName;
    private List<String> items;
    private String createdAt;
}
