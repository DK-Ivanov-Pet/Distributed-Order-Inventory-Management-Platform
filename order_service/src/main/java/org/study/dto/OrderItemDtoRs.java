package org.study.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.math.BigDecimal;

/**
 * DTO позиции заказа для ответа клиенту.
 */
@Data
@AllArgsConstructor
public class OrderItemDtoRs {
    private String productName;
    private BigDecimal unitPrice;
    private long quantity;
}
