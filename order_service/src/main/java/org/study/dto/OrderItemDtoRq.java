package org.study.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

/**
 * DTO позиции заказа при создании.
 */
@Data
@AllArgsConstructor
public class OrderItemDtoRq {
    private long productId;
    private long quantity;
}
