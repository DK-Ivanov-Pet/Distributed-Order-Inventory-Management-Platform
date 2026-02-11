package org.study.service;

import org.study.entity.Order;
import org.study.entity.OrderSaga;
import org.study.entity.util.OrderSagaStatus;

public interface OrderSagaService {

    void create(Order order);

    OrderSaga findByOrder(Order order);

    void changeStatusByOrder(OrderSagaStatus status, Order order);
}
