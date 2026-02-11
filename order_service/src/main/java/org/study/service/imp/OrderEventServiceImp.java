package org.study.service.imp;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.study.entity.Order;
import org.study.entity.OrderEvent;
import org.study.entity.util.EventType;
import org.study.repository.OrderEventRepository;
import org.study.service.OrderEventService;

import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderEventServiceImp implements OrderEventService {

    private final OrderEventRepository repository;

    @Override
    public OrderEvent create(Order order, EventType eventType, String description) {
        OrderEvent orderEvent = new OrderEvent(order, eventType, description);
        repository.save(orderEvent);
        return orderEvent;
    }

    @Override
    public List<OrderEvent> getByOrderId(long orderId) {
        return repository.findAllByOrderId(orderId);
    }
}
