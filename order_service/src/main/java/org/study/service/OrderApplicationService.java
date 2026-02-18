package org.study.service;

import org.study.dto.OrderDtoRq;
import org.study.dto.OrderDtoRs;

import java.util.List;

/**
 * Application Service для управления заказами.
 */
public interface OrderApplicationService {

    OrderDtoRs create(OrderDtoRq dto);

    OrderDtoRs findById(long id);

    List<OrderDtoRs> findAll();

    void cancelById(long id);
}
