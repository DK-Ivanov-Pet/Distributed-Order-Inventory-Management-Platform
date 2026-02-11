package org.study.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.study.entity.util.Currency;

import java.util.List;

@Data
@AllArgsConstructor
public class OrderDtoRq {
    private long customerId;
    private Currency currency;
    private List<OrderItemDtoRq> items;
}
