package org.study.service;

import org.study.dto.OrderDtoRq;
import org.study.dto.OrderDtoRs;
import org.study.entity.Order;

import java.util.List;

public interface OrderDomainService {

    OrderDtoRs save(Order order);

    Order findById(long id);

    List<OrderDtoRs> findAll();
}
