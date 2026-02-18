package org.study.service;

/**
 * Сервис для управления резервированием товаров.
 */
public interface StockReservationService {

    /**
     * Создает резерв товара по заказу.
     *
     * @param orderId идентификатор заказа
     * @param productId идентификатор товара
     * @param count количество для резервирования
     * @return true если резерв успешен, иначе false
     */
    boolean reserveItem(long orderId, long productId, long count);

    /**
     * Отменяет все резервы по заказу.
     *
     * @param orderId идентификатор заказа
     */
    void cancelAllReservationByOrderId(long orderId);
}
