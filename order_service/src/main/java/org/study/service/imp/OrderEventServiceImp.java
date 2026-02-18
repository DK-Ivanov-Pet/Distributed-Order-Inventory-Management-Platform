package org.study.service.imp;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.study.entity.Order;
import org.study.entity.OrderEvent;
import org.study.entity.util.EventType;
import org.study.repository.OrderEventRepository;
import org.study.service.OrderEventService;

import java.util.List;

/**
 * Сервис для управления событиями заказа.
 * Отвечает за создание и получение истории событий.
 */
@Service
@RequiredArgsConstructor
public class OrderEventServiceImp implements OrderEventService {

    private final OrderEventRepository repository;

    /**
     * Создает событие заказа.
     *
     * @param order заказ
     * @param eventType тип события
     * @param description описание события
     * @return созданное событие
     */
    @Override
    public OrderEvent create(Order order, EventType eventType, String description) {
        OrderEvent orderEvent = new OrderEvent(order, eventType, description);
        repository.save(orderEvent);
        return orderEvent;
    }

    /**
     * Возвращает события по заказу.
     *
     * @param orderId идентификатор заказа
     * @return список событий
     */
    @Override
    public List<OrderEvent> getByOrderId(long orderId) {
        return repository.findAllByOrderId(orderId);
    }
}
