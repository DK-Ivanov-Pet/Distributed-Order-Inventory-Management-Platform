package org.study.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.study.entity.util.Currency;

import java.math.BigDecimal;
import java.util.List;

/**
 * DTO с данными созданного или полученного заказа.
 */
@Data
@AllArgsConstructor
public class OrderDtoRs {
    private long customerId;
    private BigDecimal totalAmount;
    private Currency currency;
    private UserAddressDto address;
    private List<OrderItemDtoRs> items;
}
