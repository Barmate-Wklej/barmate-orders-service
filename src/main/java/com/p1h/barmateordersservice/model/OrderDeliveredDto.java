package com.p1h.barmateordersservice.model;

import lombok.*;
import lombok.experimental.SuperBuilder;

@Data
@NoArgsConstructor(force = true)
@EqualsAndHashCode(callSuper = true)
@SuperBuilder
public class OrderDeliveredDto extends OrderDto {

}
