package org.study.hateoas.model;

import lombok.Getter;
import lombok.Setter;
import org.springframework.hateoas.RepresentationModel;
import org.study.dto.OrderDtoRs;
import org.study.dto.OrderItemDtoRs;
import org.study.entity.util.Currency;

import java.math.BigDecimal;
import java.util.List;

/**
 * HATEOAS-модель заказа.
 * Используется для представления данных заказа с ссылками.
 */
@Getter
@Setter
public class OrderModel extends RepresentationModel<OrderModel> {

    private long customerId;
    private BigDecimal totalAmount;
    private Currency currency;
    private List<OrderItemDtoRs> items;

    public OrderModel(OrderDtoRs dto) {
        this.customerId = dto.getCustomerId();
        this.totalAmount = dto.getTotalAmount();
        this.currency = dto.getCurrency();
        this.items = dto.getItems();
    }
}
