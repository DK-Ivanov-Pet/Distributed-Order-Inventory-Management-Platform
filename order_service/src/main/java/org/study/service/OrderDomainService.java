package org.study.service;

import org.study.dto.OrderDtoRs;
import org.study.entity.Order;

import java.util.List;

/**
 * Доменный сервис для агрегата Order.
 */
public interface OrderDomainService {

    OrderDtoRs save(Order order);

    Order findById(long id);

    List<OrderDtoRs> findAll();
}
