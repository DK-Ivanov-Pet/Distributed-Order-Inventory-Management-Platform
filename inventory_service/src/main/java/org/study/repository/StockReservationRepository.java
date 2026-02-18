package org.study.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.study.entity.StockReservation;

import java.util.List;

/**
 * Репозиторий для работы с сущностью StockReservation.
 */
public interface StockReservationRepository extends JpaRepository<StockReservation, Long> {

    /**
     * Возвращает все резервы по идентификатору заказа.
     *
     * @param orderId идентификатор заказа
     * @return список резервов
     */
    List<StockReservation> findAllByOrderId(Long orderId);
}
