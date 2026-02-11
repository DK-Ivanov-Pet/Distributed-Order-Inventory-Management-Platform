package org.study.service;

import org.study.entity.StockReservation;

public interface StockReservationService {

    boolean reserveItem(long orderId, long productId, long count);

    void cancelAllReservationByOrderId(long orderId);
}
