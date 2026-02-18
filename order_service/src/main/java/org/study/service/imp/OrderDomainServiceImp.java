package org.study.service.imp;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.study.dto.OrderDtoRs;
import org.study.entity.Order;
import org.study.mapper.OrderMapper;
import org.study.repository.OrderRepository;
import org.study.service.OrderDomainService;
import org.study.util.exception.OrderNotFoundException;

import java.util.List;

/**
 * Доменный сервис для работы с агрегатом Order.
 * Инкапсулирует операции сохранения и извлечения заказов.
 */
@Service
@RequiredArgsConstructor
public class OrderDomainServiceImp implements OrderDomainService {

    private final OrderRepository repository;
    private final OrderMapper mapper;

    /**
     * Сохраняет агрегат Order.
     *
     * @param order заказ
     * @return DTO сохраненного заказа
     */
    @Override
    public OrderDtoRs save(Order order) {
        repository.save(order);
        return mapper.toDto(order);
    }

    /**
     * Возвращает заказ по id.
     *
     * @param id идентификатор заказа
     * @return агрегат Order
     * @throws OrderNotFoundException если заказ не найден
     */
    @Override
    public Order findById(long id) {
        return repository.findByIdWithItems(id)
                        .orElseThrow(OrderNotFoundException::new);
    }

    /**
     * Возвращает список всех заказов.
     *
     * @return список DTO заказов
     */
    @Override
    public List<OrderDtoRs> findAll() {
        return repository.findAll().stream()
                .map(mapper::toDto)
                .toList();
    }
}
