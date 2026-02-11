package org.study.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.study.entity.OrderEvent;

import java.util.List;

public interface OrderEventRepository extends JpaRepository<OrderEvent, Long> {

    List<OrderEvent> findAllByOrderId(long orderId);
}
