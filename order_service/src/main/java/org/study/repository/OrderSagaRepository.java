package org.study.repository;

import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.study.entity.Order;
import org.study.entity.OrderSaga;
import org.study.entity.util.OrderSagaStatus;

public interface OrderSagaRepository extends JpaRepository<OrderSaga, Long> {

    OrderSaga findByOrder(Order order);

    @Modifying
    @Transactional
    @Query("""
        update OrderSaga os
        set os.status = :status,
            os.updatedAt = CURRENT_TIMESTAMP
        where os.order = :order
    """)
    int changeStatusByOrder(@Param("status") OrderSagaStatus status,
                            @Param("order") Order order);
}
