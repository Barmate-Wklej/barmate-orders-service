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
@Document("Items")
public class ItemEntity {
    @Id
    private String id;
    private String name;
    @Builder.Default
    private boolean available = true;
}
