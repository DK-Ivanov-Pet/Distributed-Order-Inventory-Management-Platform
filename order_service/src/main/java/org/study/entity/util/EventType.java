package org.study.entity.util;

/**
 * Тип события заказа.
 */
public enum EventType {
    ORDER_CREATED,
    STOCK_RESERVED,
    STOCK_RELEASED,
    SHIPMENT_CREATED,
    ORDER_COMPLETED,
    ORDER_CANCELLED,
    ORDER_FAILED;
}
