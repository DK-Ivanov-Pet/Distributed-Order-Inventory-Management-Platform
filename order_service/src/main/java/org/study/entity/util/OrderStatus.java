package org.study.entity.util;

/**
 * Текущий статус заказа.
 */
public enum OrderStatus {
    CREATED, RESERVED, CONFIRMED, SHIPPED, COMPLETED, CANCELLED, FAILED;
}
