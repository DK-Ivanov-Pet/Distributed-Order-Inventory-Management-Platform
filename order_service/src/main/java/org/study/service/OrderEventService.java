package org.study.service;

import org.study.entity.Order;
import org.study.entity.OrderEvent;
import org.study.entity.util.EventType;

import java.util.List;

/**
 * Сервис управления событиями заказа.
 */
public interface OrderEventService {

    OrderEvent create(Order order, EventType eventType, String description);

    List<OrderEvent> getByOrderId(long orderId);
}
