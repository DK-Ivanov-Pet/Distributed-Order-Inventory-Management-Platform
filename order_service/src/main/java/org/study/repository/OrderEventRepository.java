package org.study.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.study.entity.OrderEvent;

import java.util.List;

/**
 * Репозиторий для работы с сущностью OrderEvent.
 * Предоставляет доступ к истории событий заказа.
 */
public interface OrderEventRepository extends JpaRepository<OrderEvent, Long> {

    /**
     * Возвращает список событий по идентификатору заказа.
     *
     * @param orderId идентификатор заказа
     * @return список событий заказа
     */
    List<OrderEvent> findAllByOrderId(long orderId);
}
