package org.study.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class OrderItemDtoRq {
    private long productId;
    private long quantity;
}
