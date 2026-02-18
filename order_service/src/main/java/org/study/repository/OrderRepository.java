package org.study.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.study.entity.Order;

import java.util.Optional;

/**
 * Репозиторий для работы с агрегатом Order.
 */
public interface OrderRepository extends JpaRepository<Order, Long> {

    /**
     * Получает заказ вместе с его позициями (items).
     * Использует join fetch для предотвращения LazyInitializationException.
     *
     * @param id идентификатор заказа
     * @return Optional с заказом и загруженными позициями
     */
    @Query("select o from Order o join fetch o.items where o.id = :id")
    Optional<Order> findByIdWithItems(@Param("id") long id);
}
