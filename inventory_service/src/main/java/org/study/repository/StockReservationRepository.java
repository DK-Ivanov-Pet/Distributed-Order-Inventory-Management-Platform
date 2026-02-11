package org.study.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.study.entity.StockReservation;

import java.util.List;

public interface StockReservationRepository extends JpaRepository<StockReservation, Long> {

    List<StockReservation> findAllByOrderId(Long orderId);
}
